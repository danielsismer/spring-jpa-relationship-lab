package com.ecommerce.relationship.presentation.dto.response;

import com.ecommerce.relationship.domain.entity.Funcionario;

import java.util.List;

public record DepartamentoResponseDTO (
        Long id,
        String nome,
        List<Funcionario> funcionarios
){
}
