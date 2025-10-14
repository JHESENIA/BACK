package com.empresa.controller;

import com.empresa.entity.CapacitacionEmpleado;
import com.empresa.service.CapacitacionEmpleadoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/capacitaciones-empleados")
@CrossOrigin(origins = "*")
public class CapacitacionEmpleadoController {

    private final CapacitacionEmpleadoService service;

    public CapacitacionEmpleadoController(CapacitacionEmpleadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<CapacitacionEmpleado> listar() {
        return service.listar();
    }

    @PostMapping
    public CapacitacionEmpleado guardar(@RequestBody CapacitacionEmpleado capacitacionEmpleado) {
        return service.guardar(capacitacionEmpleado);
    }

    @PutMapping("/{id}")
    public CapacitacionEmpleado actualizar(@PathVariable Long id, @RequestBody CapacitacionEmpleado capacitacionEmpleado) {
        capacitacionEmpleado.setId(id);
        return service.guardar(capacitacionEmpleado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}