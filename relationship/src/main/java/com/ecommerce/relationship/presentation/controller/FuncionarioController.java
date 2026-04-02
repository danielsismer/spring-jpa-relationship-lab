package com.ecommerce.relationship.presentation.controller;

import com.ecommerce.relationship.application.service.FuncionarioService;
import com.ecommerce.relationship.presentation.dto.request.FuncionarioRequestDTO;
import com.ecommerce.relationship.presentation.dto.response.FuncionarioResponseDTO;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionarios")
@RequiredArgsConstructor
public class FuncionarioController {

    private final FuncionarioService service;

    @PostMapping
    public ResponseEntity<FuncionarioResponseDTO> save(@RequestBody FuncionarioRequestDTO funcionarioRequestDTO){
        return ResponseEntity
                .status(201)
                .body(service.save(funcionarioRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<FuncionarioResponseDTO>> findAll(@RequestParam(required = false) String nome){
        return ResponseEntity
                .status(200)
                .body(service.findAll(nome));
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> update(@Valid @RequestBody FuncionarioRequestDTO funcionarioRequestDTO, @PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.update(funcionarioRequestDTO, id));
    }

    // filters

    @GetMapping("/departamentos/{id}")
    public ResponseEntity<List<FuncionarioResponseDTO>> findByDepartamentId(@PathVariable Long id){
        return ResponseEntity
                .status(200)
                .body(service.findByDepartamentId(id));
    }

    @GetMapping("/departamentos/{nome}")
    public ResponseEntity<List<FuncionarioResponseDTO>> findByName(@PathVariable String nome){
        return ResponseEntity
                .status(200)
                .body(service.findByName(nome));
    }

    @GetMapping("/departamentos")
    public ResponseEntity<List<FuncionarioResponseDTO>> findByDeptAndName(
            @RequestParam Long deptId,
            @RequestParam String nome) {

        return ResponseEntity
                .status(200)
                .body(service.findByDeptIdAndName(deptId, nome));
    }
}
