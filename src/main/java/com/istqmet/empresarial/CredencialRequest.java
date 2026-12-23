package com.itsqmet.empresarial;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CredencialRequest(
        @NotBlank(message = "El codigo de tarjeta es obligatorio") @Size(max = 30) String codigoTarjeta,
        @NotBlank(message = "El nivel de acceso es obligatorio") @Size(max = 50) String nivelAcceso,
        Boolean activa,
        @NotNull(message = "El empleadoId es obligatorio") Long empleadoId
) {}
