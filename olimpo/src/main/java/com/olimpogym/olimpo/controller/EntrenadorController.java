
package com.olimpogym.olimpo.controller;

import com.olimpogym.olimpo.entity.Entrenador;
import com.olimpogym.olimpo.service.EntrenadorService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/entrenadores")
public class EntrenadorController {

    private final EntrenadorService entrenadorService;

    public EntrenadorController(EntrenadorService entrenadorService) {
        this.entrenadorService = entrenadorService;
    }

    @GetMapping
    public List<Entrenador> listarEntrenadores() {
        return entrenadorService.listarEntrenadores();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Entrenador> buscarPorId(@PathVariable Integer id) {

        Optional<Entrenador> entrenador = entrenadorService.buscarPorId(id);

        if (entrenador.isPresent()) {
            return ResponseEntity.ok(entrenador.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Entrenador> guardarEntrenador(@RequestBody Entrenador entrenador) {

        Entrenador nuevoEntrenador = entrenadorService.guardarEntrenador(entrenador);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEntrenador);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Entrenador> actualizarEntrenador(
            @PathVariable Integer id,
            @RequestBody Entrenador datosEntrenador) {

        Optional<Entrenador> entrenadorEncontrado = entrenadorService.buscarPorId(id);

        if (entrenadorEncontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Entrenador entrenador = entrenadorEncontrado.get();

        entrenador.setNombre(datosEntrenador.getNombre());
        entrenador.setApellido(datosEntrenador.getApellido());
        entrenador.setDocumento(datosEntrenador.getDocumento());
        entrenador.setTelefono(datosEntrenador.getTelefono());
        entrenador.setCorreo(datosEntrenador.getCorreo());
        entrenador.setEspecialidad(datosEntrenador.getEspecialidad());

        Entrenador actualizado = entrenadorService.guardarEntrenador(entrenador);

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEntrenador(@PathVariable Integer id) {

        Optional<Entrenador> entrenador = entrenadorService.buscarPorId(id);

        if (entrenador.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        entrenadorService.eliminarEntrenador(id);

        return ResponseEntity.noContent().build();
    }
}
