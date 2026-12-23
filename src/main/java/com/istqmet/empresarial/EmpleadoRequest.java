package com.istqmet.empresarial;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.List;

public record EmpleadoRequest(
        @NotBlank(message = "El nombre es obligatorio") @Size(max = 100) String nombre,
        @NotBlank(message = "El apellido es obligatorio") @Size(max = 100) String apellido,
        @NotBlank(message = "El cargo es obligatorio") @Size(max = 100) String cargo,
        @NotNull(message = "El salario es obligatorio") @Positive(message = "El salario debe ser mayor a 0") Double salario,
        @NotNull(message = "El departamentoId es obligatorio") Long departamentoId,
        List<Long> proyectoIds
) {}
