package com.empresa.service;

import com.empresa.entity.Vacacion;
import com.empresa.exception.ResourceNotFoundException;
import com.empresa.repository.VacacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VacacionService {

    private final VacacionRepository repository;

    public VacacionService(VacacionRepository repository) {
        this.repository = repository;
    }

    public List<Vacacion> listar() {
        return repository.findAll();
    }

    public Vacacion obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vacación no encontrada con ID: " + id));
    }

    public Vacacion guardar(Vacacion vacacion) {
        return repository.save(vacacion);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar. Vacación no encontrada con ID: " + id);
        }
        repository.deleteById(id);
    }
}