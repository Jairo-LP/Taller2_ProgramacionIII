package com.istqmet.empresarial;

public record ProyectoResponse(
        Long id,
        String nombre,
        String descripcion,
        Double presupuesto,
        int totalEmpleados
) {
    public static ProyectoResponse desdeEntidad(Proyecto p) {
        return new ProyectoResponse(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getPresupuesto(),
                p.getEmpleados() != null ? p.getEmpleados().size() : 0
        );
    }
}
