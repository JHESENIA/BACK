package com.empresa.repository;

import com.empresa.entity.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {
    // Spring Data JPA crea los métodos findAll(), findById(), save(), delete(), etc.
    // Si necesitas consultas más específicas, como "buscar todas las asistencias de un empleado",
    // las puedes definir aquí. Ejemplo:
    // List<Asistencia> findByEmpleadoId(Long empleadoId);
}