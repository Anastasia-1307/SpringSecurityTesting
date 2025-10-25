package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.AuthRequest;
import org.example.dto.AuthResponse;
import org.example.dto.RegisterRequest;
import org.example.model.ERole;
import org.example.model.RoleModel;
import org.example.model.UserModel;
import org.example.repository.RoleRepository;
import org.example.repository.UserRepository;
import org.example.security.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final RoleRepository roleRepository;
    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(), request.getPassword()
                )
        );

        UserModel user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilizatorul nu a fost găsit"));

        String token = jwtUtil.generateToken(user);
        return new AuthResponse(token);
    }

    public void register(RegisterRequest request) {
        // găsește RoleModel din baza de date corespunzător rolului implicit
        RoleModel defaultRole = roleRepository.findByRole(ERole.CUMPARATOR)
                .orElseThrow(() -> new RuntimeException("Rolul nu a fost găsit"));

        UserModel user = new UserModel();
        user.setUsername(request.getEmail()); // username = email
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoles(Set.of(defaultRole)); // Set<RoleModel>

        userRepository.save(user);
    }
}
