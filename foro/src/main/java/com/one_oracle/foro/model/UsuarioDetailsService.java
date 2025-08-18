package com.one_oracle.foro.model;

import com.one_oracle.foro.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements UserDetailsService {
    private final UsuarioRepository repo;

    public UsuarioDetailsService(UsuarioRepository repo) { this.repo = repo; }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // username = request.usuario() (correo) en tu login
        return repo.findByCorreoElectronico(username)
                .orElseThrow(() -> new UsernameNotFoundException("No existe: " + username));
    }
}