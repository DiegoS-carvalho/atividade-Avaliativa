
package com.example.avaliativa.dto;

import java.time.LocalDate;

public record MatriculaResponseDTO(
        Long id,
        LocalDate dataMatricula,
        Long alunoId,
        String alunoNome,
        Long cursoId,
        String cursoTitulo
) {
}
