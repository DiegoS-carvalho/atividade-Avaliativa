
package com.example.avaliativa.controller;

import com.example.avaliativa.dto.MatriculaRequestDTO;
import com.example.avaliativa.dto.MatriculaResponseDTO;
import com.example.avaliativa.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatriculaResponseDTO salvar(@Valid @RequestBody MatriculaRequestDTO dto) {
        return matriculaService.salvar(dto);
    }

    @GetMapping
    public List<MatriculaResponseDTO> listar() {
        return matriculaService.listar();
    }

    @GetMapping("/{id}")
    public MatriculaResponseDTO buscarPorId(@PathVariable Long id) {
        return matriculaService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        matriculaService.excluir(id);
    }
}
