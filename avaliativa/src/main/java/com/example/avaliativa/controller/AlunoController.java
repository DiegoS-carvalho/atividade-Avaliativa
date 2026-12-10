
package com.example.avaliativa.controller;

import com.example.avaliativa.dto.AlunoRequestDTO;
import com.example.avaliativa.dto.AlunoResponseDTO;
import com.example.avaliativa.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlunoResponseDTO salvar(@Valid @RequestBody AlunoRequestDTO dto) {
        return alunoService.salvar(dto);
    }

    @GetMapping
    public List<AlunoResponseDTO> listar() {
        return alunoService.listar();
    }

    @GetMapping("/{id}")
    public AlunoResponseDTO buscarPorId(@PathVariable Long id) {
        return alunoService.buscarPorId(id);
    }
}
