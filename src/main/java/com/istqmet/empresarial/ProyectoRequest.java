package com.itsqmet.empresarial;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProyectoRequest(
        @NotBlank(message = "El nombre del proyecto es obligatorio") @Size(max = 120) String nombre,
        @Size(max = 255) String descripcion,
        @NotNull(message = "El presupuesto es obligatorio") @Positive(message = "El presupuesto debe ser mayor a 0") Double presupuesto
) {}
