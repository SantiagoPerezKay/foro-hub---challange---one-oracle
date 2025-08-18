package com.one_oracle.foro.repository;

import com.one_oracle.foro.model.TopicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TopicoRepository extends JpaRepository<TopicoEntity,Long> {
}
