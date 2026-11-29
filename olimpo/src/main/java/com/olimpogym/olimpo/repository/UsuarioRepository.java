
package com.olimpogym.olimpo.repository;

import com.olimpogym.olimpo.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}

