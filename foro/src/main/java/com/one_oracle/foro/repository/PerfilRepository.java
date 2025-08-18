package com.one_oracle.foro.repository;

import com.one_oracle.foro.model.PerfilEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PerfilRepository extends JpaRepository<PerfilEntity, Long> {
    Optional<PerfilEntity> findByNombre(String nombre);
}