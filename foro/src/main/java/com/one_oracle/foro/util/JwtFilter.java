package com.one_oracle.foro.util;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.one_oracle.foro.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Autowired
    public JwtFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {

        String authorizationHeader = request.getHeader("Authorization");

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            String token = authorizationHeader.substring(7);

            try {
                // Verificar token
                DecodedJWT decoded = jwtService.verify(token);
                String username = decoded.getSubject();

                // Solo setear si todavía no hay autenticación en contexto
                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    // Podrías mapear los roles desde el claim "roles"
                    var roles = decoded.getClaim("roles").asList(String.class);
                    List<GrantedAuthority> authorities = roles != null
                            ? roles.stream()
                            .map(r -> (GrantedAuthority) () -> r)
                            .collect(Collectors.toList())
                            : Collections.emptyList();
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(username, null, authorities);
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (Exception ex) {
                // Si el token no es válido, lo ignoramos (no autenticamos)
                // Podrías loguear el error si lo necesitás
            }
        }

        chain.doFilter(request, response);
    }
}