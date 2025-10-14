package com.empresa.service;
import com.empresa.entity.Reconocimiento;
import com.empresa.exception.ResourceNotFoundException;
import com.empresa.repository.ReconocimientoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ReconocimientoService {
    private final ReconocimientoRepository repository;
    public ReconocimientoService(ReconocimientoRepository r) { this.repository = r; }
    public List<Reconocimiento> listar() { return repository.findAll(); }
    public Reconocimiento obtenerPorId(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Reconocimiento no encontrado con ID: " + id)); }
    public Reconocimiento guardar(Reconocimiento r) { return repository.save(r); }
    public void eliminar(Long id) { if (!repository.existsById(id)) { throw new ResourceNotFoundException("Reconocimiento no encontrado"); } repository.deleteById(id); }
}