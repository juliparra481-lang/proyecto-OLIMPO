
package com.olimpogym.olimpo.controller;

import com.olimpogym.olimpo.entity.Plan;
import com.olimpogym.olimpo.service.PlanService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/planes")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    // Consultar todos los planes
    @GetMapping
    public List<Plan> listarPlanes() {
        return planService.listarPlanes();
    }

    // Consultar un plan por ID
    @GetMapping("/{id}")
    public ResponseEntity<Plan> buscarPorId(@PathVariable Integer id) {

        Optional<Plan> plan = planService.buscarPorId(id);

        if (plan.isPresent()) {
            return ResponseEntity.ok(plan.get());
        }

        return ResponseEntity.notFound().build();
    }

    // Registrar un nuevo plan
    @PostMapping
    public ResponseEntity<Plan> guardarPlan(@RequestBody Plan plan) {

        Plan nuevoPlan = planService.guardarPlan(plan);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPlan);
    }

    // Actualizar un plan
    @PutMapping("/{id}")
    public ResponseEntity<Plan> actualizarPlan(
            @PathVariable Integer id,
            @RequestBody Plan datosPlan) {

        Optional<Plan> planEncontrado = planService.buscarPorId(id);

        if (planEncontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Plan plan = planEncontrado.get();

        plan.setNombre(datosPlan.getNombre());
        plan.setDuracionDias(datosPlan.getDuracionDias());
        plan.setPrecio(datosPlan.getPrecio());

        Plan actualizado = planService.guardarPlan(plan);

        return ResponseEntity.ok(actualizado);
    }

    // Eliminar un plan
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPlan(@PathVariable Integer id) {

        Optional<Plan> plan = planService.buscarPorId(id);

        if (plan.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        planService.eliminarPlan(id);

        return ResponseEntity.noContent().build();
    }
}

