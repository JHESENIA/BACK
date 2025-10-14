package com.empresa.service;
import com.empresa.entity.Documento;
import com.empresa.exception.ResourceNotFoundException;
import com.empresa.repository.DocumentoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DocumentoService {
    private final DocumentoRepository repository;
    public DocumentoService(DocumentoRepository r) { this.repository = r; }
    public List<Documento> listar() { return repository.findAll(); }
    public Documento obtenerPorId(Long id) { return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Documento no encontrado con ID: " + id)); }
    public Documento guardar(Documento d) { return repository.save(d); }
    public void eliminar(Long id) { if (!repository.existsById(id)) { throw new ResourceNotFoundException("Documento no encontrado"); } repository.deleteById(id); }
}