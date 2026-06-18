package com.raizes.backend.repository;

import com.raizes.backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    @Query("SELECT u FROM Usuario u WHERE UPPER(u.email) = UPPER(:email)")
    Optional<Usuario> findByEmail(@Param("email") String email);
}