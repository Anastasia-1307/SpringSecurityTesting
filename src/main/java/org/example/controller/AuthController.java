package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.AuthRequest;
import org.example.dto.AuthResponse;
import org.example.dto.RefreshRequest;
import org.example.dto.RegisterRequest;
import org.example.model.ERole;
import org.example.model.UserModel;
import org.example.security.JwtService;
import org.example.security.JwtUser;
import org.example.security.TokenType;
import org.example.service.AuthService;
import org.example.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    // ------------------ LOGIN ------------------
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    // ------------------ REGISTER ------------------
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        Set<ERole> defaultRoles = Set.of(ERole.ROLE_CUMPARATOR); // rol implicit
        userService.registerUser(
                request.getUsername(),
                request.getEmail(),
                request.getPassword(),
                defaultRoles
        );

        return ResponseEntity.ok("User registered successfully");
    }

    // ------------------ REFRESH ------------------
    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestBody RefreshRequest request) {
        try {
            String refreshToken = request.getRefreshToken();
            String username = jwtService.extractUsername(refreshToken, TokenType.REFRESH);

            UserModel user = userService.getUserByUsername(username);
            if (user == null) {
                return ResponseEntity.status(404).body("Userul nu a fost găsit!");
            }

            JwtUser jwtUser = new JwtUser(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getPassword(),
                    user.getRoles().stream()
                            .map(role -> new SimpleGrantedAuthority(role.getRole().name()))
                            .collect(Collectors.toList())
            );

            if (!jwtService.isTokenValid(refreshToken, jwtUser, TokenType.REFRESH)) {
                return ResponseEntity.status(401).body("Token invalid sau expirat!");
            }

            String newAccessToken = jwtService.generateAccessToken(jwtUser);
            return ResponseEntity.ok(new AuthResponse(newAccessToken, refreshToken));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(401).body("Token invalid: " + e.getMessage());
        }
    }

    // ------------------ LOGOUT ------------------
    //in authoritation bearer token la logout pun tokenul de access
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                // invalidăm toate cookie-urile (în special refreshToken)
                cookie.setValue("");
                cookie.setPath("/");
                cookie.setMaxAge(0);
                response.addCookie(cookie);
            }
        }

        // opțional: poți invalida și refresh tokenul din baza de date
        return ResponseEntity.ok("Logout successful");
    }
}
