package com.empresa.service;
import com.empresa.entity.Comunicado;
import com.empresa.exception.ResourceNotFoundException;
import com.empresa.repository.ComunicadoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ComunicadoService {
    private final ComunicadoRepository repository;
    public ComunicadoService(ComunicadoRepository r) { this.repository = r; }
    public List<Comunicado> listar() { return repository.findAll(); }
    public Comunicado obtenerPorId(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Comunicado no encontrado con ID: " + id)); }
    public Comunicado guardar(Comunicado c) { return repository.save(c); }
    public void eliminar(Long id) { if (!repository.existsById(id)) { throw new ResourceNotFoundException("Comunicado no encontrado"); } repository.deleteById(id); }
}