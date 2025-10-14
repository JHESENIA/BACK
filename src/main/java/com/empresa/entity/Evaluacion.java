package com.empresa.entity;

import com.empresa.entity.enums.TipoEvaluacion;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "evaluaciones")
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleado_id")
    private Empleado empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluador_id")
    private Empleado evaluador;

    @Enumerated(EnumType.STRING)
    private TipoEvaluacion tipo;

    private Integer puntuacion;

    @Lob
    private String comentarios;

    private LocalDate fecha;
}