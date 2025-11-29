package org.example.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import java.util.prefs.Preferences;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final JwtUserDetailsService userDetailsService;


    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        String requestURI = request.getRequestURI();

        if(requestURI.equals("/refresh")) {
            String refreshToken = extractTokenFromCookie(request, "refresh_token");
            if(refreshToken == null || !jwtService.isTokenValid(refreshToken, TokenType.REFRESH)) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or missing refresh token!");
                return;
            }
            String username = jwtService.extractUsername(refreshToken, TokenType.REFRESH);
            UserDetails authUserDetails = userDetailsService.loadUserByUsername(username);
            Authentication authentication = new UsernamePasswordAuthenticationToken(authUserDetails, null, authUserDetails.getAuthorities());

        }


        System.out.println("Request path: " + request.getServletPath());
        System.out.println("Authorization header: " + request.getHeader("Authorization"));
        String path = request.getServletPath();

        // Ignoră endpoint-urile publice
        if (path.startsWith("/api/auth/")) {
            filterChain.doFilter(request, response);
            return;
        }
        // Extrage tokenul din header
        final String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new AccessDeniedException("Missing or invalid Authorization header");
        }
        final String jwtToken = authHeader.substring(7);
        final String username;

        try {
            username = jwtService.extractUsername(jwtToken, TokenType.ACCESS);
        } catch (Exception e) {
            throw new AccessDeniedException("Invalid JWT token: " + e.getMessage());
        }

        if (username == null) {
            throw new AccessDeniedException("JWT does not contain a valid username");
        }


        // Dacă utilizatorul nu e deja autentificat
        // Validează tokenul de acces, creeaza tokenul la auth
        if (SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);


                if (!jwtService.isTokenValid(jwtToken, userDetails, TokenType.ACCESS)) {
                    throw new AccessDeniedException("JWT token is expired or invalid");
                }

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                SecurityContextHolder.getContext().setAuthentication(authToken);
            }

            filterChain.doFilter(request, response);
        }

        private String extractTokenFromCookie(HttpServletRequest request, String cookieName) {
        if(request.getCookies() == null) return null;
        for(Cookie cookie: request.getCookies()) {
            if(cookie.getName().equals(cookieName)) {
                return cookie.getValue();
            }
        }
        return null;
        }
    }