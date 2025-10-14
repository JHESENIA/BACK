package com.empresa.repository;

import com.empresa.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional; // Asegúrate de importar Optional

@Repository
// Nota: El ID del empleado es Long en las entidades que te di, asegúrate de que sea consistente.
// Si es Integer, déjalo como está.
public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    // AÑADE ESTA LÍNEA
    Optional<Empleado> findByCorreo(String correo);

}