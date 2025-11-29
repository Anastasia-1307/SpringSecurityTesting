package org.example.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.example.model.CumparatorModel;
import org.example.model.UserModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.Key;

import java.util.Date;
@Component
public class JwtUtil {

    @Value("${jwt.secret-access}")
    private String ACCESS_SECRET;

    @Value("${jwt.secret-refresh}")
    private String REFRESH_SECRET;

    @Value("${jwt.expiration-access-ms}")
    private long JWT_ACCESS_EXPIRATION_MS;

    @Value("${jwt.expiration-refresh-ms}")
    private long JWT_REFRESH_EXPIRATION_MS;



    public String generateToken(UserModel user) {
        Key accessKey = Keys.hmacShaKeyFor(ACCESS_SECRET.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .setSubject(user.getUsername()) // username în loc de email
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_ACCESS_EXPIRATION_MS))
                .signWith(accessKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public String generateRefreshToken(UserModel user) {
        Key refreshKey = Keys.hmacShaKeyFor(REFRESH_SECRET.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .setSubject(user.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + JWT_REFRESH_EXPIRATION_MS))
                .signWith(refreshKey, SignatureAlgorithm.HS256)
                .compact();
    }
//extrage username-ul din token
    public String extractUsername(String token, TokenType type) {
        Key key;
        if (type == TokenType.ACCESS) {
            key = Keys.hmacShaKeyFor(ACCESS_SECRET.getBytes(StandardCharsets.UTF_8));
        } else { // REFRESH
            key = Keys.hmacShaKeyFor(REFRESH_SECRET.getBytes(StandardCharsets.UTF_8));
        }
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}