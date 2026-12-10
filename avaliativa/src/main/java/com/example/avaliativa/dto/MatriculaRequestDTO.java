
package com.example.avaliativa.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record MatriculaRequestDTO(

        @NotNull(message = "A data da matrícula é obrigatória")
        LocalDate dataMatricula,

        @NotNull(message = "O ID do aluno é obrigatório")
        Long alunoId,

        @NotNull(message = "O ID do curso é obrigatório")
        Long cursoId

) {
}
