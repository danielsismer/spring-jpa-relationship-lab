package com.ecommerce.relationship.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

public record FuncionarioRequestDTO(

        @NotBlank
        String nome,
        @CPF
        String cpf,
        @NotNull
        Long departamentoId

) {
}
