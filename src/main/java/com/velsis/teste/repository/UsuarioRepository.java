package com.velsis.teste.repository;

import com.velsis.teste.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Busca paginada com filtro por qualquer parte do nome (case-insensitive)
    Page<Usuario> findByNomeContainingIgnoreCase(String nome, Pageable pageable);
}