package org.example.security;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

//cumparator autentificat care verifica valabilitatea JWT
@Getter
@RequiredArgsConstructor
public class JwtCumparator implements UserDetails {

    private final Long id;
    private final String nume;
    private final String prenume;
    private final String email;
    private final String adresa;
    private final String password;


    private final Collection<? extends GrantedAuthority> authorities;

    // Implementările metodele din UserDetails
    @Override
    public String getUsername() {
        return email; // username este email-ul
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // poți modifica după nevoie
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
