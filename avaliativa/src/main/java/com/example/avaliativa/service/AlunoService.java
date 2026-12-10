
package com.example.avaliativa.service;

import com.example.avaliativa.dto.AlunoRequestDTO;
import com.example.avaliativa.dto.AlunoResponseDTO;
import com.example.avaliativa.model.Aluno;
import com.example.avaliativa.repository.AlunoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public AlunoResponseDTO salvar(AlunoRequestDTO dto) {
        Aluno aluno = new Aluno(dto.nome(), dto.email());

        Aluno salvo = alunoRepository.save(aluno);

        return new AlunoResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getEmail()
        );
    }

    public List<AlunoResponseDTO> listar() {
        return alunoRepository.findAll()
                .stream()
                .map(aluno -> new AlunoResponseDTO(
                        aluno.getId(),
                        aluno.getNome(),
                        aluno.getEmail()
                ))
                .toList();
    }

    public AlunoResponseDTO buscarPorId(Long id) {
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Aluno não encontrado"));

        return new AlunoResponseDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail()
        );
    }
}
