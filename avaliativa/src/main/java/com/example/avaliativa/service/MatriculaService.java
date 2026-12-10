
package com.example.avaliativa.service;

import com.example.avaliativa.dto.MatriculaRequestDTO;
import com.example.avaliativa.dto.MatriculaResponseDTO;
import com.example.avaliativa.model.Aluno;
import com.example.avaliativa.model.Curso;
import com.example.avaliativa.model.Matricula;
import com.example.avaliativa.repository.AlunoRepository;
import com.example.avaliativa.repository.CursoRepository;
import com.example.avaliativa.repository.MatriculaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    public MatriculaService(
            MatriculaRepository matriculaRepository,
            AlunoRepository alunoRepository,
            CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
    }

    public MatriculaResponseDTO salvar(MatriculaRequestDTO dto) {

        Aluno aluno = alunoRepository.findById(dto.alunoId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Aluno não encontrado"));

        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Curso não encontrado"));

        Matricula matricula = new Matricula(
                dto.dataMatricula(),
                aluno,
                curso
        );

        Matricula salva = matriculaRepository.save(matricula);

        return converterParaDTO(salva);
    }

    public List<MatriculaResponseDTO> listar() {
        return matriculaRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public MatriculaResponseDTO buscarPorId(Long id) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Matrícula não encontrada"));

        return converterParaDTO(matricula);
    }

    public void excluir(Long id) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Matrícula não encontrada"));

        matriculaRepository.delete(matricula);
    }

    private MatriculaResponseDTO converterParaDTO(Matricula matricula) {
        return new MatriculaResponseDTO(
                matricula.getId(),
                matricula.getDataMatricula(),
                matricula.getAluno().getId(),
                matricula.getAluno().getNome(),
                matricula.getCurso().getId(),
                matricula.getCurso().getTitulo()
        );
    }
}
