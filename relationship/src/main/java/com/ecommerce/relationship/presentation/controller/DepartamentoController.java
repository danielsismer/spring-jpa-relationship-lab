package com.ecommerce.relationship.presentation.controller;

import com.ecommerce.relationship.application.service.DepartamentoService;
import com.ecommerce.relationship.presentation.dto.request.DepartamentoRequestDTO;
import com.ecommerce.relationship.presentation.dto.response.DepartamentoResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/departamentos")
public class DepartamentoController {

    private final DepartamentoService service;

    @PostMapping
    public ResponseEntity<DepartamentoResponseDTO> save(@RequestBody DepartamentoRequestDTO departamentoRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(departamentoRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<DepartamentoResponseDTO>> findAll(@RequestParam(required = false) String nome){
        return ResponseEntity
                .status(200)
                .body(service.findAll(nome));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartamentoResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        service.deleteById(id);
        return ResponseEntity
                .noContent()
                .build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartamentoResponseDTO> update(@RequestBody @Valid DepartamentoRequestDTO departamentoRequestDTO, @PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.update(departamentoRequestDTO, id));
    }
}
