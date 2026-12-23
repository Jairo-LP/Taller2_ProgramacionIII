package com.itsqmet.empresarial;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
    @Query("SELECT DISTINCT e FROM Empleado e LEFT JOIN FETCH e.departamento LEFT JOIN FETCH e.credencial LEFT JOIN FETCH e.proyectos ORDER BY e.id ASC")
    List<Empleado> findAllConRelaciones();
}
