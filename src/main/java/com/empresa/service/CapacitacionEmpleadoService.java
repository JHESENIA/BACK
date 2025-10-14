package com.empresa.service;

import com.empresa.entity.CapacitacionEmpleado;
import com.empresa.exception.ResourceNotFoundException;
import com.empresa.repository.CapacitacionEmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CapacitacionEmpleadoService {

    private final CapacitacionEmpleadoRepository repository;

    public CapacitacionEmpleadoService(CapacitacionEmpleadoRepository repository) {
        this.repository = repository;
    }

    public List<CapacitacionEmpleado> listar() {
        return repository.findAll();
    }

    public CapacitacionEmpleado obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Registro de Capacitación-Empleado no encontrado con ID: " + id));
    }

    public CapacitacionEmpleado guardar(CapacitacionEmpleado capacitacionEmpleado) {
        return repository.save(capacitacionEmpleado);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar. Registro no encontrado con ID: " + id);
        }
        repository.deleteById(id);
    }
}