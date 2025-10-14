package com.empresa.controller;

import com.empresa.entity.Asistencia;
import com.empresa.service.AsistenciaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
@CrossOrigin(origins = "*")
public class AsistenciaController {

    private final AsistenciaService service;

    public AsistenciaController(AsistenciaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Asistencia> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Asistencia> obtenerPorId(@PathVariable Long id) {
        Asistencia asistencia = service.obtenerPorId(id);
        // Es una buena práctica devolver 404 si no se encuentra
        return asistencia != null ? ResponseEntity.ok(asistencia) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Asistencia guardar(@RequestBody Asistencia asistencia) {
        return service.guardar(asistencia);
    }

    @PutMapping("/{id}")
    public Asistencia actualizar(@PathVariable Long id, @RequestBody Asistencia asistencia) {
        // Asegúrate de que el ID del objeto coincida con el de la URL
        asistencia.setId(id);
        return service.guardar(asistencia);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}