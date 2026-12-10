
package com.example.avaliativa.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AlunoRequestDTO(

        @NotBlank(message = "O nome é obrigatório")
        @Size(min = 2, message = "O nome deve ter pelo menos 2 caracteres")
        String nome,

        @NotBlank(message = "O email é obrigatório")
        @Email(message = "Informe um email válido")
        String email

) {
}
