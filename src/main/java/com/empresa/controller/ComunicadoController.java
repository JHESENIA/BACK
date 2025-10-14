package com.empresa.controller;

import com.empresa.entity.Comunicado;
import com.empresa.service.ComunicadoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comunicados")
@CrossOrigin(origins = "*")
public class ComunicadoController {

    private final ComunicadoService service;

    public ComunicadoController(ComunicadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Comunicado> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comunicado> obtenerPorId(@PathVariable Long id) {
        Comunicado comunicado = service.obtenerPorId(id);
        return comunicado != null ? ResponseEntity.ok(comunicado) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Comunicado guardar(@RequestBody Comunicado comunicado) {
        return service.guardar(comunicado);
    }

    @PutMapping("/{id}")
    public Comunicado actualizar(@PathVariable Long id, @RequestBody Comunicado comunicado) {
        comunicado.setId(id);
        return service.guardar(comunicado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}