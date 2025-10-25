package org.example.security;


import lombok.RequiredArgsConstructor;
import org.example.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
//Este puntea între baza de date și Spring Security.
//Transformă UserModel → JwtUser (UserDetails).
//Maparea rolurilor permite autorizarea bazată pe roluri.
//daca userul nu exista - User not found exception
@RequiredArgsConstructor
@Service
public class JwtUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .map(user -> new JwtUser(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getPassword(),
                        user.getRoles().stream()
                                .map(role -> new SimpleGrantedAuthority(role.getRole().name()))
                                .toList() // transformă Set<RoleModel> în List<GrantedAuthority>
                ))
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}