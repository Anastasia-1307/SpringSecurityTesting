package org.example.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
//limitează numărul de request-uri de la un anumit IP într-o perioadă de timp
@Component
public class RateLimitFilter extends OncePerRequestFilter {
private final ConcurrentHashMap<String, AtomicInteger> requests = new ConcurrentHashMap<>();

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String ip = request.getRemoteAddr(); //Obține adresa IP a clientului care a făcut cererea.
        requests.putIfAbsent(ip, new AtomicInteger(0)); // Dacă acel IP nu există deja în mapă, este adăugat cu contorul 0.

        if(requests.get(ip).incrementAndGet() > 50) { //  Se incrementează contorul pentru acel IP (`incrementAndGet()` → adaugă 1 și returnează noua valoare).
            response.setStatus(429); // daca valoarea depaseste 50 - Se setează codul HTTP `429` („Too Many Requests”),
            response.getWriter().write("Rate limit exceeded. Try again later."); //mesaj de raspuns
            return; // oprește filtrul
        }

        filterChain.doFilter(request, response); // Dacă limita nu a fost depășită, cererea este transmisă mai departe către următorul filtru sau controller (logica normală).
    }

}
