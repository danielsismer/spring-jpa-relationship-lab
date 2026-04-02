package com.ecommerce.relationship.presentation.dto.response;

public record FuncionarioResponseDTO(
        Long id,
        String nome,
        String cpf,
        String nomeDepartamento
) {
}
