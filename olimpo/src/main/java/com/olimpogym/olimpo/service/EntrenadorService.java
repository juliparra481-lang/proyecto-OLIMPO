package com.olimpogym.olimpo.service;

import com.olimpogym.olimpo.entity.Entrenador;
import com.olimpogym.olimpo.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public EntrenadorService(EntrenadorRepository entrenadorRepository) {
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Entrenador> listarEntrenadores() {
        return entrenadorRepository.findAll();
    }

    public Optional<Entrenador> buscarPorId(Integer id) {
        return entrenadorRepository.findById(id);
    }

    public Entrenador guardarEntrenador(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    public void eliminarEntrenador(Integer id) {
        entrenadorRepository.deleteById(id);
    }
}
