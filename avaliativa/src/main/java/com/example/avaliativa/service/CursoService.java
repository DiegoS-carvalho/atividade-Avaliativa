
package com.example.avaliativa.service;

import com.example.avaliativa.dto.CursoRequestDTO;
import com.example.avaliativa.dto.CursoResponseDTO;
import com.example.avaliativa.model.Curso;
import com.example.avaliativa.repository.CursoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public CursoResponseDTO salvar(CursoRequestDTO dto) {
        Curso curso = new Curso(
                dto.titulo(),
                dto.cargaHoraria(),
                dto.ativo()
        );

        Curso salvo = cursoRepository.save(curso);

        return new CursoResponseDTO(
                salvo.getId(),
                salvo.getTitulo(),
                salvo.getCargaHoraria(),
                salvo.getAtivo()
        );
    }

    public List<CursoResponseDTO> listar() {
        return cursoRepository.findAll()
                .stream()
                .map(curso -> new CursoResponseDTO(
                        curso.getId(),
                        curso.getTitulo(),
                        curso.getCargaHoraria(),
                        curso.getAtivo()
                ))
                .toList();
    }

    public CursoResponseDTO buscarPorId(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Curso não encontrado"));

        return new CursoResponseDTO(
                curso.getId(),
                curso.getTitulo(),
                curso.getCargaHoraria(),
                curso.getAtivo()
        );
    }
}
