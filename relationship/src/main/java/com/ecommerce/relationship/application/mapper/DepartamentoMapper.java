package com.ecommerce.relationship.application.mapper;

import com.ecommerce.relationship.domain.entity.Departamento;
import com.ecommerce.relationship.presentation.dto.request.DepartamentoRequestDTO;
import com.ecommerce.relationship.presentation.dto.response.DepartamentoResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class DepartamentoMapper {

    public Departamento toEntity(DepartamentoRequestDTO departamentoRequestDTO){
        return new Departamento(
                departamentoRequestDTO.nome()
        );
    }

    public DepartamentoResponseDTO toResponse(Departamento departamento){
        return new DepartamentoResponseDTO(
                departamento.getId(),
                departamento.getNome(),
                departamento.getFuncionarios()
        );
    }

}
