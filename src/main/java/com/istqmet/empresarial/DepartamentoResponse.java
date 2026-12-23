package com.istqmet.empresarial;

public record DepartamentoResponse (
        Long id,
        String nombre,
        String ubicacion,
        int totalEmpleados
) {
    public static DepartamentoResponse desdeEntidad (Departamento d){
        return new DepartamentoResponse(
                d.getId(),
                d.getNombre(),
                d.getUbicacion(),
                d.getEmpleados() !=null ? d.getEmpleados().size() : 0
        );
    }
}
