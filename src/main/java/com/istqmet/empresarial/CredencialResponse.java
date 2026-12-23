package com.istqmet.empresarial;

public record CredencialResponse(
        Long id,
        String codigoTarjeta,
        String nivelAcceso,
        Boolean activa,
        Long empleadoId,
        String empleadoNombre
) {
    public static CredencialResponse desdeEntidad(Credencial c) {
        Empleado emp = c.getEmpleado();
        return new CredencialResponse(
                c.getId(),
                c.getCodigoTarjeta(),
                c.getNivelAcceso(),
                c.getActiva(),
                emp != null ? emp.getId() : null,
                emp != null ? emp.getNombre() + " " + emp.getApellido() : null
        );
    }
}
