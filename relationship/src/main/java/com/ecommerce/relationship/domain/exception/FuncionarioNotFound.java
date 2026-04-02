package com.ecommerce.relationship.domain.exception;

public class FuncionarioNotFound extends RuntimeException {
    public FuncionarioNotFound() {
        super("Funcionário não Encontrado.");
    }
}