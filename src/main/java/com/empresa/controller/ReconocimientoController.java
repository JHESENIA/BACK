package com.empresa.controller;

import com.empresa.entity.Reconocimiento;
import com.empresa.service.ReconocimientoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reconocimientos")
@CrossOrigin(origins = "*")
public class ReconocimientoController {

    private final ReconocimientoService service;

    public ReconocimientoController(ReconocimientoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Reconocimiento> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reconocimiento> obtenerPorId(@PathVariable Long id) {
        Reconocimiento reconocimiento = service.obtenerPorId(id);
        return reconocimiento != null ? ResponseEntity.ok(reconocimiento) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Reconocimiento guardar(@RequestBody Reconocimiento reconocimiento) {
        return service.guardar(reconocimiento);
    }

    @PutMapping("/{id}")
    public Reconocimiento actualizar(@PathVariable Long id, @RequestBody Reconocimiento reconocimiento) {
        reconocimiento.setId(id);
        return service.guardar(reconocimiento);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}