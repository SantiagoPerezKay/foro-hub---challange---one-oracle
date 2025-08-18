package com.one_oracle.foro.service;

import com.one_oracle.foro.model.TopicoEntity;
import com.one_oracle.foro.repository.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TopicoService {
    @Autowired
    TopicoRepository topicoRepository;

    public TopicoEntity nuevoTopico (TopicoEntity topicoEntity){
        return topicoRepository.save(topicoEntity);
    }

    public List<TopicoEntity> listarTopicos (){
            return topicoRepository.findAll();
    }
    
    public Optional<TopicoEntity> listarPorId(Long id){
        return topicoRepository.findById(id);
    }

    public boolean actualizar(Long id, TopicoEntity topicoEntity) {
        Optional<TopicoEntity> topico = topicoRepository.findById(id);

        if (topico.isPresent()) {
            TopicoEntity existente = topico.get();

            existente.setAutor(topicoEntity.getAutor());
            existente.setMensaje(topicoEntity.getMensaje());
            existente.setCurso(topicoEntity.getCurso());
            existente.setTitulo(topicoEntity.getTitulo());
            existente.setFechaCreacion(topicoEntity.getFechaCreacion());




            topicoRepository.save(existente);
            return true;
        }
        return false;
    }
    public boolean eliminar(Long id) {
        Optional<TopicoEntity> topico = topicoRepository.findById(id);

        if (topico.isPresent()) {
            TopicoEntity existente = topico.get();


            existente.setStatus("CERRADO");

            topicoRepository.save(existente);
            return true;
        }
        return false;
    }

}
