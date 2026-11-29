
package com.olimpogym.olimpo.controller;

import com.olimpogym.olimpo.entity.Usuario;
import com.olimpogym.olimpo.service.UsuarioService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // Consultar todos los usuarios
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    // Consultar un usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Integer id) {

        Optional<Usuario> usuario = usuarioService.buscarPorId(id);

        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        }

        return ResponseEntity.notFound().build();
    }

    // Registrar un nuevo usuario
    @PostMapping
    public ResponseEntity<Usuario> guardarUsuario(@RequestBody Usuario usuario) {

        Usuario nuevoUsuario = usuarioService.guardarUsuario(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    // Actualizar un usuario
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizarUsuario(
            @PathVariable Integer id,
            @RequestBody Usuario datosUsuario) {

        Optional<Usuario> usuarioEncontrado = usuarioService.buscarPorId(id);

        if (usuarioEncontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Usuario usuario = usuarioEncontrado.get();

        usuario.setUsuario(datosUsuario.getUsuario());
        usuario.setContrasena(datosUsuario.getContrasena());
        usuario.setRol(datosUsuario.getRol());

        Usuario actualizado = usuarioService.guardarUsuario(usuario);

        return ResponseEntity.ok(actualizado);
    }

    // Eliminar un usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Integer id) {

        Optional<Usuario> usuario = usuarioService.buscarPorId(id);

        if (usuario.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        usuarioService.eliminarUsuario(id);

        return ResponseEntity.noContent().build();
    }
}

