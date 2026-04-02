package com.ecommerce.relationship.application.service;

import com.ecommerce.relationship.application.mapper.DepartamentoMapper;
import com.ecommerce.relationship.domain.entity.Departamento;
import com.ecommerce.relationship.domain.exception.DepartamentoNotFound;
import com.ecommerce.relationship.infrastructure.DepartamentoRepository;
import com.ecommerce.relationship.infrastructure.specification.DepartamentoSpecification;
import com.ecommerce.relationship.presentation.dto.request.DepartamentoRequestDTO;
import com.ecommerce.relationship.presentation.dto.response.DepartamentoResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartamentoService {

    private final DepartamentoMapper mapper;
    private final DepartamentoRepository repository;

    public DepartamentoResponseDTO save(DepartamentoRequestDTO departamentoRequestDTO) {
        Departamento departamento = mapper.toEntity(departamentoRequestDTO);
        return mapper.toResponse(repository.save(departamento));
    }

    public List<DepartamentoResponseDTO> findAll(String nome) {
        return repository.findAll(Specification.where(DepartamentoSpecification.filterName(nome)))
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public DepartamentoResponseDTO findById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(DepartamentoNotFound::new);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public DepartamentoResponseDTO update(DepartamentoRequestDTO departamentoRequestDTO, Long id) {
        Departamento departamento = repository.findById(id)
                .orElseThrow(DepartamentoNotFound::new);

        departamento.setNome(departamentoRequestDTO.nome());

        return mapper.toResponse(repository.save(departamento));
    }
}
