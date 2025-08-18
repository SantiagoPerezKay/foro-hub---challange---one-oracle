package com.one_oracle.foro.controller;

import com.one_oracle.foro.model.TopicoEntity;
import com.one_oracle.foro.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/topico")
public class TopicoController {

    @Autowired
    TopicoService topicoService;

    @GetMapping("/listar")
    public ResponseEntity<List<TopicoEntity>> listarTopicos() {
        return ResponseEntity.ok(topicoService.listarTopicos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoEntity> obtenerTopicoPorId(@PathVariable Long id) {
        Optional<TopicoEntity> topico = topicoService.listarPorId(id);
        if (topico.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(topico.get());
    }

    @PostMapping("/nuevo")
    public ResponseEntity<TopicoEntity> nuevoTopico(@Valid @RequestBody TopicoEntity topico) {
        TopicoEntity nuevo = topicoService.nuevoTopico(topico);
        return ResponseEntity.ok(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoEntity> actualizarTopico(
            @PathVariable Long id,
            @Valid @RequestBody TopicoEntity datosActualizados) {
        if (topicoService.actualizar(id, datosActualizados)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.badRequest().build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<TopicoEntity> actualizarTopico(
            @PathVariable Long id
            ) {
        if (topicoService.eliminar(id)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.badRequest().build();
    }
}
