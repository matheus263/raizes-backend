package com.raizes.backend.repository;

import com.raizes.backend.model.Fidelidade;
import com.raizes.backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FidelidadeRepository extends JpaRepository<Fidelidade, Long> {
    Optional<Fidelidade> findByCliente(Usuario cliente);
}