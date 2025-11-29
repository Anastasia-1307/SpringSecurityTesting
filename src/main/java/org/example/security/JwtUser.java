package org.example.security;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
//pentru a verifica token-ul JWT și pentru a seta autentificarea în SecurityContext,
// autentificare și autorizare în Spring Security. - verificata de interfata UserDetails
@Getter
@RequiredArgsConstructor
public class  JwtUser implements UserDetails {

    private final Long id;
    private final String username;
    private final String email;

    @JsonIgnore
    private final String password;

    private final Collection<? extends GrantedAuthority> authorities;

    @Override
    public String getUsername() {
        return username; // autentificarea se face prin username
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }
// daca userul e activ si are nevoie de auth
    @Override
    public boolean isEnabled() { return true; }
}

