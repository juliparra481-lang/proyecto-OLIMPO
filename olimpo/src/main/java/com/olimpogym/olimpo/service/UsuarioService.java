
package com.olimpogym.olimpo.service;

import com.olimpogym.olimpo.entity.Usuario;
import com.olimpogym.olimpo.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder; // NUEVO: la herramienta BCrypt

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Consultar todos los usuarios
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    // Buscar usuario por ID
    public Optional<Usuario> buscarPorId(Integer id) {
        return usuarioRepository.findById(id);
    }

    // Guardar usuario: ANTES de guardar, cifra la contraseña con BCrypt
    public Usuario guardarUsuario(Usuario usuario) {
        String contrasenaCifrada = passwordEncoder.encode(usuario.getContrasena());
        usuario.setContrasena(contrasenaCifrada);
        return usuarioRepository.save(usuario);
    }

    // Login: devuelve el usuario si el nombre existe Y la contraseña coincide
    public Optional<Usuario> login(String nombreUsuario, String contrasena) {

        Optional<Usuario> usuario = usuarioRepository.findByUsuario(nombreUsuario);

        // matches() cifra lo que escribió la persona y lo compara con lo guardado
        if (usuario.isPresent() && passwordEncoder.matches(contrasena, usuario.get().getContrasena())) {
            return usuario;
        }

        return Optional.empty();
    }

    // Eliminar usuario
    public void eliminarUsuario(Integer id) {
        usuarioRepository.deleteById(id);
    }
}

