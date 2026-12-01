package com.olimpogym.olimpo.repository;

import com.olimpogym.olimpo.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Spring crea la consulta leyendo el nombre del método:
    // SELECT * FROM usuarios WHERE usuario = ?
    Optional<Usuario> findByUsuario(String usuario);
}
