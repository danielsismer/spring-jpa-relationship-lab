package com.ecommerce.relationship.infrastructure.specification;

import com.ecommerce.relationship.domain.entity.Departamento;
import org.springframework.data.jpa.domain.Specification;

public class DepartamentoSpecification {

    public static Specification<Departamento> filterName(String nome){
        return (root, query, criteriaBuilder) -> {
            if (nome == null || nome.isBlank()) return null;
            return criteriaBuilder.like(criteriaBuilder.lower(root.get("nome")), "%"+nome+"%");
        };
    }
}
