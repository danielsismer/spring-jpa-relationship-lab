package com.ecommerce.relationship.infrastructure;

import com.ecommerce.relationship.domain.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    List<Funcionario> findByDepartamentoId(Long departamentoId);

    List<Funcionario> findByNome(String nome);

    List<Funcionario> findByDepartamentoIdAndNomeContainingIgnoreCase(Long departamentoId, String nome);
}
