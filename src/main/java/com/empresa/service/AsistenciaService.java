package com.empresa.service;

import com.empresa.entity.Asistencia;
import com.empresa.exception.ResourceNotFoundException;
import com.empresa.repository.AsistenciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AsistenciaService {

    private final AsistenciaRepository repository;

    public AsistenciaService(AsistenciaRepository repository) {
        this.repository = repository;
    }

    public List<Asistencia> listar() {
        return repository.findAll();
    }

    public Asistencia obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asistencia no encontrada con ID: " + id));
    }

    public Asistencia guardar(Asistencia asistencia) {
        return repository.save(asistencia);
    }

    // El método guardar también sirve para actualizar si el objeto ya tiene un ID
    public Asistencia actualizar(Long id, Asistencia asistenciaDetalles) {
        Asistencia asistencia = obtenerPorId(id); // Reutilizamos para verificar que existe
        asistencia.setFecha(asistenciaDetalles.getFecha());
        asistencia.setHoraEntrada(asistenciaDetalles.getHoraEntrada());
        asistencia.setHoraSalida(asistenciaDetalles.getHoraSalida());
        asistencia.setHorasTrabajadas(asistenciaDetalles.getHorasTrabajadas());
        asistencia.setPermiso(asistenciaDetalles.getPermiso());
        asistencia.setEmpleado(asistenciaDetalles.getEmpleado());
        return repository.save(asistencia);
    }

    public void eliminar(Long id) {
        Asistencia asistencia = obtenerPorId(id); // Para asegurar que existe antes de borrar
        repository.delete(asistencia);
    }
}