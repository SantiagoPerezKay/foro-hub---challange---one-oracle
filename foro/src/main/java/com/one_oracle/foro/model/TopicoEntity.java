package com.one_oracle.foro.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "topicos")
@Getter
@Setter
public class TopicoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título no puede estar vacío")
    private String titulo;

    @NotBlank(message = "El mensaje no puede estar vacío")
    private String mensaje;

    @NotNull(message = "La fecha de creación es obligatoria")
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @NotBlank(message = "El estado es obligatorio")
    private String status;


    // Muchos tópicos pueden ser creados por un mismo usuario
    @ManyToOne
    @JoinColumn(name = "autor_id", nullable = false)
    private UsuarioEntity autor;

    // Un tópico puede tener muchas respuestas
    @OneToMany(mappedBy = "topico", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RespuestaEntity> respuestas = new ArrayList<>();

    // Curso (dependiendo si lo implementas como entidad o simple String)
    @NotBlank(message = "El curso es obligatorio")
    private String curso;
}
