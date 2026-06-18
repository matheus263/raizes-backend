package com.raizes.backend.repository;

import com.raizes.backend.model.MovimentacaoEstoque;
import com.raizes.backend.model.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoque, Long> {
    List<MovimentacaoEstoque> findByEstoque(Estoque estoque);
}