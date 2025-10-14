package com.empresa.controller;

import com.empresa.entity.Vacacion;
import com.empresa.service.VacacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vacaciones")
@CrossOrigin(origins = "*")
public class VacacionController {

    private final VacacionService service;

    public VacacionController(VacacionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vacacion> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vacacion> obtenerPorId(@PathVariable Long id) {
        Vacacion vacacion = service.obtenerPorId(id);
        return vacacion != null ? ResponseEntity.ok(vacacion) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Vacacion guardar(@RequestBody Vacacion vacacion) {
        return service.guardar(vacacion);
    }

    @PutMapping("/{id}")
    public Vacacion actualizar(@PathVariable Long id, @RequestBody Vacacion vacacion) {
        vacacion.setId(id);
        return service.guardar(vacacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}