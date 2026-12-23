package com.itsqmet.empresarial;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CredencialRepository extends JpaRepository<Credencial, Long> {
    boolean existsByCodigoTarjetaIgnoreCase(String codigoTarjeta);
    boolean existsByEmpleadoId(Long empleadoId);
}
