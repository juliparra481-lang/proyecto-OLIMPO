package com.olimpogym.olimpo.controller;

import com.olimpogym.olimpo.dto.LoginRequest;
import com.olimpogym.olimpo.entity.Usuario;
import com.olimpogym.olimpo.service.UsuarioService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Iniciar sesión
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest datos) {

        Optional<Usuario> usuario = usuarioService.login(datos.getUsuario(), datos.getContrasena());

        if (usuario.isEmpty()) {
            // 401: usuario o contraseña incorrectos
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("mensaje", "Usuario o contraseña incorrectos"));
        }

        // Por ahora devolvemos quién es y su rol (en el paso 3 se agrega el token JWT)
        return ResponseEntity.ok(Map.of(
                "mensaje", "Inicio de sesión exitoso",
                "usuario", usuario.get().getUsuario(),
                "rol", usuario.get().getRol()
        ));
    }
}
