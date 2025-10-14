package com.empresa.controller;

import com.empresa.entity.Empleado;
import com.empresa.service.EmpleadoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    // (Aquí iría el código para el login que ya tienes o que hará tu compañero)

    // --- AÑADE ESTE CÓDIGO ---
    private final EmpleadoService empleadoService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(EmpleadoService empleadoService, PasswordEncoder passwordEncoder) {
        this.empleadoService = empleadoService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<Empleado> register(@RequestBody Empleado empleado) {
        // Encriptamos la contraseña antes de guardarla
        empleado.setPassword(passwordEncoder.encode(empleado.getPassword()));
        Empleado nuevoEmpleado = empleadoService.guardar(empleado);
        return ResponseEntity.ok(nuevoEmpleado);
    }
    // --- FIN DEL CÓDIGO A AÑADIR ---
}