package org.example.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import static org.example.security.TokenType.ACCESS;

@Service
@RequiredArgsConstructor
public class JwtService {

    @Value("${jwt.secret-access}")
    private String ACCESS_SECRET;

    @Value("${jwt.secret-refresh}")
    private String REFRESH_SECRET;

    @Value("${jwt.expiration-access-ms}")
    private long JWT_ACCESS_EXPIRATION_MS;

    @Value("${jwt.expiration-refresh-ms}")
    private long JWT_REFRESH_EXPIRATION_MS;


    private Key getSigningKey(TokenType tokenType) {
        String secret = (tokenType == ACCESS) ? ACCESS_SECRET : REFRESH_SECRET;
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    private String buildToken(Map<String, Object> extraClaims, UserDetails user, TokenType tokenType) {
        long expiration = (tokenType == ACCESS) ? JWT_ACCESS_EXPIRATION_MS : JWT_REFRESH_EXPIRATION_MS;

        return Jwts.builder()
                .setClaims(extraClaims)
                .setSubject(user.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey(tokenType), SignatureAlgorithm.HS256)
                .compact();
    }

    // Generează tokenul de acces
    public String generateAccessToken(JwtUser user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("role", user.getAuthorities());
        claims.put("username", user.getUsername());

        return buildToken(claims, user, ACCESS);
    }

    // Generează tokenul de refresh
    public String generateRefreshToken(UserDetails user) {
        return buildToken(new HashMap<>(), user, TokenType.REFRESH);
    }




    public String extractUsername(String token, TokenType type) {
        return extractClaim(token, Claims::getSubject, type);
    }
//primeste JWT si extrage payload-ul
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver, TokenType type) {
        final Claims claims = extractAllClaims(token, type);
        return claimsResolver.apply(claims);
    }
//verifica semnatura tokenului, extrage toate claim-urile
    private Claims extractAllClaims(String token, TokenType type) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey(type))
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Date extractExpiration(String token, TokenType type) {
        return extractClaim(token, Claims::getExpiration, type);
    }

    private boolean isTokenExpired(String token, TokenType type) {
        return extractExpiration(token, type).before(new Date());
    }

    // --- Validare token ---

    // Verifică dacă tokenul aparține unui user și nu a expirat
    public boolean isTokenValid(String token, UserDetails userDetails, TokenType type) {
        final String username = extractUsername(token, type);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token, type);
    }

    // Verifică doar dacă tokenul este valid (fără user)
    public boolean isTokenValid(String token, TokenType type) {
        try {
            extractAllClaims(token, type); // dacă e invalid, va arunca excepție
            return !isTokenExpired(token, type);
        } catch (Exception e) {
            System.out.println("Token invalid: " + e.getMessage());
            return false;
        }
    }
}
