
package com.example.avaliativa.controller;

import com.example.avaliativa.dto.CursoRequestDTO;
import com.example.avaliativa.dto.CursoResponseDTO;
import com.example.avaliativa.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CursoResponseDTO salvar(@Valid @RequestBody CursoRequestDTO dto) {
        return cursoService.salvar(dto);
    }

    @GetMapping
    public List<CursoResponseDTO> listar() {
        return cursoService.listar();
    }

    @GetMapping("/{id}")
    public CursoResponseDTO buscarPorId(@PathVariable Long id) {
        return cursoService.buscarPorId(id);
    }
}
