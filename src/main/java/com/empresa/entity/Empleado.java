package com.empresa.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.Set;

@Data
@Entity
@Table(name = "empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombres;
    private String apellidos;
    private String dni;
    private String correo;
    private String telefono;
    private String cargo;
    private LocalDate fechaIngreso;
    private String password;

    // Relación con Rol (manejada por el otro desarrollador)
    @ManyToOne
    @JoinColumn(name = "rol_id")
    private Rol rol;

    // Aquí se definen las relaciones inversas a tus módulos
    @OneToMany(mappedBy = "empleado")
    private Set<Asistencia> asistencias;

    @OneToMany(mappedBy = "empleado")
    private Set<Vacacion> vacaciones;

    // ... y así para las demás entidades (Evaluacion, Reconocimiento, etc.)
}