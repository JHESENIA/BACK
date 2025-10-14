package com.empresa.controller;

import com.empresa.entity.Capacitacion;
import com.empresa.service.CapacitacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/capacitaciones")
@CrossOrigin(origins = "*")
public class CapacitacionController {

    private final CapacitacionService service;

    public CapacitacionController(CapacitacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Capacitacion> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Capacitacion> obtenerPorId(@PathVariable Long id) {
        Capacitacion capacitacion = service.obtenerPorId(id);
        return capacitacion != null ? ResponseEntity.ok(capacitacion) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Capacitacion guardar(@RequestBody Capacitacion capacitacion) {
        return service.guardar(capacitacion);
    }

    @PutMapping("/{id}")
    public Capacitacion actualizar(@PathVariable Long id, @RequestBody Capacitacion capacitacion) {
        capacitacion.setId(id);
        return service.guardar(capacitacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}