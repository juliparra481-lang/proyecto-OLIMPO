package com.olimpogym.olimpo.controller;

import com.olimpogym.olimpo.entity.Membresia;
import com.olimpogym.olimpo.service.MembresiaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/membresias")
public class MembresiaController {

    private final MembresiaService membresiaService;

    public MembresiaController(MembresiaService membresiaService) {
        this.membresiaService = membresiaService;
    }

    // Consultar todas las membresías
    @GetMapping
    public List<Membresia> listarMembresias() {
        return membresiaService.listarMembresias();
    }

    // Consultar una membresía por ID
    @GetMapping("/{id}")
    public ResponseEntity<Membresia> buscarPorId(@PathVariable Integer id) {

        Optional<Membresia> membresia = membresiaService.buscarPorId(id);

        if (membresia.isPresent()) {
            return ResponseEntity.ok(membresia.get());
        }

        return ResponseEntity.notFound().build();
    }

    // Registrar una nueva membresía
    @PostMapping
    public ResponseEntity<Membresia> guardarMembresia(@RequestBody Membresia membresia) {

        Membresia nuevaMembresia = membresiaService.guardarMembresia(membresia);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevaMembresia);
    }

    // Actualizar una membresía
    @PutMapping("/{id}")
    public ResponseEntity<Membresia> actualizarMembresia(
            @PathVariable Integer id,
            @RequestBody Membresia datosMembresia) {

        Optional<Membresia> membresiaEncontrada = membresiaService.buscarPorId(id);

        if (membresiaEncontrada.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Membresia membresia = membresiaEncontrada.get();

        membresia.setCliente(datosMembresia.getCliente());
        membresia.setPlan(datosMembresia.getPlan());
        membresia.setFechaInicio(datosMembresia.getFechaInicio());

        Membresia actualizada = membresiaService.guardarMembresia(membresia);

        return ResponseEntity.ok(actualizada);
    }

    // Eliminar una membresía
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMembresia(@PathVariable Integer id) {

        Optional<Membresia> membresia = membresiaService.buscarPorId(id);

        if (membresia.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        membresiaService.eliminarMembresia(id);

        return ResponseEntity.noContent().build();
    }
}
