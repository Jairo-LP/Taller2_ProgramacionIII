package com.istqmet.empresarial;

import java.util.List;

public record EmpleadoResponse(
        Long id,
        String nombre,
        String apellido,
        String cargo,
        Double salario,
        Long departamentoId,
        String departamentoNombre,
        String credencialCodigo,
        List<Long> proyectoIds,
        List<String> proyectoNombres
) {
    public static EmpleadoResponse desdeEntidad(Empleado e) {
        List<Long> pIds = e.getProyectos().stream().map(Proyecto::getId).sorted().toList();
        List<String> pNombres = e.getProyectos().stream().map(Proyecto::getNombre).sorted().toList();
        return new EmpleadoResponse(
                e.getId(),
                e.getNombre(),
                e.getApellido(),
                e.getCargo(),
                e.getSalario(),
                e.getDepartamento() != null ? e.getDepartamento().getId() : null,
                e.getDepartamento() != null ? e.getDepartamento().getNombre() : "",
                e.getCredencial() != null ? e.getCredencial().getCodigoTarjeta() : null,
                pIds,
                pNombres
        );
    }
}
