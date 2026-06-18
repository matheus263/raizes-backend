package com.raizes.backend.repository;

import com.raizes.backend.model.Estoque;
import com.raizes.backend.model.Unidade;
import com.raizes.backend.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {
    Optional<Estoque> findByUnidadeAndProduto(Unidade unidade, Produto produto);
}