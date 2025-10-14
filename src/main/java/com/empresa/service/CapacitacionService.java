package com.empresa.service;

import com.empresa.entity.Capacitacion;
import com.empresa.exception.ResourceNotFoundException;
import com.empresa.repository.CapacitacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CapacitacionService {

    private final CapacitacionRepository repository;

    public CapacitacionService(CapacitacionRepository repository) {
        this.repository = repository;
    }

    public List<Capacitacion> listar() {
        return repository.findAll();
    }

    public Capacitacion obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Capacitación no encontrada con ID: " + id));
    }

    public Capacitacion guardar(Capacitacion capacitacion) {
        return repository.save(capacitacion);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar. Capacitación no encontrada con ID: " + id);
        }
        repository.deleteById(id);
    }
}