package com.istqmet.empresarial;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DepartamentoRequest (
        @NotBlank(message = "El nombre del departamento es obligatorio")
        @Size(max = 75)
        String nombre,

        @Size(max = 75)
        String ubicacion
) {}
