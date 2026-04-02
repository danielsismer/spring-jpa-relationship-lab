package com.ecommerce.relationship.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;

public record DepartamentoRequestDTO (
        @NotBlank
        String nome
){
}
