package com.ecommerce.relationship.application.mapper;

import com.ecommerce.relationship.domain.entity.Funcionario;
import com.ecommerce.relationship.presentation.dto.request.FuncionarioRequestDTO;
import com.ecommerce.relationship.presentation.dto.response.FuncionarioResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class FuncionarioMapper {

    public Funcionario toEntity(FuncionarioRequestDTO funcionarioRequestDTO){
        return new Funcionario (
                funcionarioRequestDTO.cpf(),
                funcionarioRequestDTO.nome()
        );
    }

    public FuncionarioResponseDTO toResponse(Funcionario funcionario){
        return new FuncionarioResponseDTO(
                funcionario.getId(),
                funcionario.getNome(),
                funcionario.getCpf(),
                funcionario.getDepartamento().getNome()
        );
    }

}
