package com.olimpogym.olimpo.repository;


import com.olimpogym.olimpo.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

    @Repository
    public interface PlanRepository extends JpaRepository<Plan, Integer> {
    }
