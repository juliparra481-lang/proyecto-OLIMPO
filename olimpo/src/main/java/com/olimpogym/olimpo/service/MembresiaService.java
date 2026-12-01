package com.olimpogym.olimpo.service;

import com.olimpogym.olimpo.entity.Membresia;
import com.olimpogym.olimpo.entity.Plan;
import com.olimpogym.olimpo.repository.MembresiaRepository;
import com.olimpogym.olimpo.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MembresiaService {

    private final MembresiaRepository membresiaRepository;
    private final PlanRepository planRepository;

    public MembresiaService(MembresiaRepository membresiaRepository, PlanRepository planRepository) {
        this.membresiaRepository = membresiaRepository;
        this.planRepository = planRepository;
    }

    // Consultar todas las membresías
    public List<Membresia> listarMembresias() {
        return membresiaRepository.findAll();
    }

    // Buscar membresía por ID
    public Optional<Membresia> buscarPorId(Integer id) {
        return membresiaRepository.findById(id);
    }

    // Guardar membresía: antes de guardar calcula la fecha de vencimiento
    public Membresia guardarMembresia(Membresia membresia) {

        // Si no mandan fecha de inicio, empieza hoy
        if (membresia.getFechaInicio() == null) {
            membresia.setFechaInicio(LocalDate.now());
        }

        // Buscar el plan para saber cuántos días dura
        Plan plan = planRepository.findById(membresia.getPlan().getIdPlan()).orElseThrow();

        // Vencimiento = fecha de inicio + días del plan
        membresia.setFechaVencimiento(membresia.getFechaInicio().plusDays(plan.getDuracionDias()));

        return membresiaRepository.save(membresia);
    }

    // Eliminar membresía
    public void eliminarMembresia(Integer id) {
        membresiaRepository.deleteById(id);
    }
}
