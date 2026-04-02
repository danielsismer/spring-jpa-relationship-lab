package com.ecommerce.relationship.application.service;

import com.ecommerce.relationship.application.mapper.FuncionarioMapper;
import com.ecommerce.relationship.domain.entity.Departamento;
import com.ecommerce.relationship.domain.entity.Funcionario;
import com.ecommerce.relationship.domain.exception.DepartamentoNotFound;
import com.ecommerce.relationship.domain.exception.FuncionarioNotFound;
import com.ecommerce.relationship.infrastructure.DepartamentoRepository;
import com.ecommerce.relationship.infrastructure.FuncionarioRepository;
import com.ecommerce.relationship.presentation.dto.request.FuncionarioRequestDTO;
import com.ecommerce.relationship.presentation.dto.response.FuncionarioResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioRepository repository;
    private final DepartamentoRepository departamentoRepository;
    private final FuncionarioMapper mapper;

    public FuncionarioResponseDTO save(FuncionarioRequestDTO funcionarioRequestDTO) {
        Departamento departamento = departamentoRepository.findById(funcionarioRequestDTO.departamentoId())
                .orElseThrow(DepartamentoNotFound::new);

        Funcionario funcionario = mapper.toEntity(funcionarioRequestDTO);
        funcionario.setDepartamento(departamento);
        return mapper.toResponse(repository.save(funcionario));
    }

    public List<FuncionarioResponseDTO> findAll(String nome) {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public FuncionarioResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(FuncionarioNotFound::new);
    }


    public FuncionarioResponseDTO update(FuncionarioRequestDTO funcionarioRequestDTO, Long id) {
        Funcionario funcionario = repository.findById(id)
                .orElseThrow(FuncionarioNotFound::new);

        Departamento departamento = departamentoRepository.findById(funcionarioRequestDTO.departamentoId())
                .orElseThrow(DepartamentoNotFound::new);

        funcionario.setNome(funcionarioRequestDTO.nome());
        funcionario.setCpf(funcionarioRequestDTO.cpf());
        funcionario.setDepartamento(departamento);

        return mapper.toResponse(repository.save(funcionario));

    }

    public List<FuncionarioResponseDTO> findByDepartamentId(Long id) {
        Departamento departamento = departamentoRepository.findById(id)
                .orElseThrow(DepartamentoNotFound::new);

        return repository.findByDepartamentoId(id)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<FuncionarioResponseDTO> findByName(String nome) {
        return repository.findByNome(nome)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }


    public List<FuncionarioResponseDTO> findByDeptIdAndName(Long deptId, String nome) {
        return repository.findByDepartamentoIdAndNomeContainingIgnoreCase(deptId, nome)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
