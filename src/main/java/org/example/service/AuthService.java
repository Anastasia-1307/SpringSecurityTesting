package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.AuthRequest;
import org.example.dto.AuthResponse;
import org.example.dto.RegisterRequest;
import org.example.model.ERole;
import org.example.model.UserModel;
import org.example.repository.UserRepository;
import org.example.security.JwtService;
import org.example.security.JwtUser;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final UserService userService;
    private final JwtService jwtService;

    public AuthResponse login(AuthRequest request) {
        // autentificare
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword()
                )
        );

        // căutăm userul în baza de date
        UserModel user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Utilizatorul nu a fost găsit"));

        // construim obiectul JwtUser
        JwtUser jwtUser = new JwtUser(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getPassword(),
                user.getRoles().stream()
                        .map(role -> new SimpleGrantedAuthority(role.getRole().name()))
                        .collect(Collectors.toList())
        );

        // generăm token-urile JWT
        String accessToken = jwtService.generateAccessToken(jwtUser);
        String refreshToken = jwtService.generateRefreshToken(jwtUser);

        return new AuthResponse(accessToken, refreshToken);
    }

    public void register(RegisterRequest request) {
        userService.registerUser(
                request.getUsername(),
                request.getEmail(),
                request.getPassword(),
                Set.of(ERole.ROLE_CUMPARATOR)
        );
    }
}
