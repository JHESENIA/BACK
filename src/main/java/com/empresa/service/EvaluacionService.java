package com.empresa.service;
import com.empresa.entity.Evaluacion;
import com.empresa.exception.ResourceNotFoundException;
import com.empresa.repository.EvaluacionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EvaluacionService {
    private final EvaluacionRepository repository;
    public EvaluacionService(EvaluacionRepository r) { this.repository = r; }
    public List<Evaluacion> listar() { return repository.findAll(); }
    public Evaluacion obtenerPorId(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Evaluación no encontrada con ID: " + id)); }
    public Evaluacion guardar(Evaluacion e) { return repository.save(e); }
    public void eliminar(Long id) { if (!repository.existsById(id)) { throw new ResourceNotFoundException("Evaluación no encontrada"); } repository.deleteById(id); }
}