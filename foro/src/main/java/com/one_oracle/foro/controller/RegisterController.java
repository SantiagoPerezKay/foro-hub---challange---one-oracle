package com.one_oracle.foro.controller;

import com.one_oracle.foro.DTO.RegisterRequest;
import com.one_oracle.foro.model.PerfilEntity;
import com.one_oracle.foro.model.UsuarioEntity;
import com.one_oracle.foro.repository.PerfilRepository;
import com.one_oracle.foro.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/auth")
public class RegisterController {

    private final UsuarioRepository usuarioRepository;
    private final PerfilRepository perfilRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterController(UsuarioRepository usuarioRepository,
                              PerfilRepository perfilRepository,
                              PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.perfilRepository = perfilRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        if (usuarioRepository.findByCorreoElectronico(request.correo()).isPresent()) {
            return ResponseEntity.badRequest().body("El correo ya está registrado");
        }

        // Buscar rol por defecto (ROLE_USER)
        PerfilEntity rolUser = perfilRepository.findByNombre("ROLE_USER")
                .orElseGet(() -> {
                    PerfilEntity nuevo = new PerfilEntity();
                    nuevo.setNombre("ROLE_USER");
                    return perfilRepository.save(nuevo);
                });

        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setNombre(request.nombre());
        usuario.setCorreoElectronico(request.correo());
        usuario.setContrasena(passwordEncoder.encode(request.password())); // << hasheo aquí
        usuario.setPerfiles(Set.of(rolUser));

        usuarioRepository.save(usuario);

        return ResponseEntity.ok("Usuario registrado con éxito");
    }
}