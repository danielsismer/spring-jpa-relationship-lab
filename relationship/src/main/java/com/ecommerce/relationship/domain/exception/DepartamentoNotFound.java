package com.ecommerce.relationship.domain.exception;

public class DepartamentoNotFound extends RuntimeException {
    public DepartamentoNotFound(){
        super("Departamento não Encontrado.");
    }
}
