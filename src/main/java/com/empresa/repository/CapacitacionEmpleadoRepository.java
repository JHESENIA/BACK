package com.empresa.repository;

import com.empresa.entity.CapacitacionEmpleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CapacitacionEmpleadoRepository extends JpaRepository<CapacitacionEmpleado, Long> {
}