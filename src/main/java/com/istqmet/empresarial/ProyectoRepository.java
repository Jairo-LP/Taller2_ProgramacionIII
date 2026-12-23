package com.itsqmet.empresarial;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
}
