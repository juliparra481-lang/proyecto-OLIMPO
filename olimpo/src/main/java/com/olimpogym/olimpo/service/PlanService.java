package com.olimpogym.olimpo.service;

import com.olimpogym.olimpo.entity.Plan;
import com.olimpogym.olimpo.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlanService {

    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public List<Plan> listarPlanes() {
        return planRepository.findAll();
    }

    public Optional<Plan> buscarPorId(Integer id) {
        return planRepository.findById(id);
    }

    public Plan guardarPlan(Plan plan) {
        return planRepository.save(plan);
    }

    public void eliminarPlan(Integer id) {
        planRepository.deleteById(id);
    }
}
