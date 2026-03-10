package com.alura.foro_hub.domain.autenticacion;

import jakarta.validation.constraints.NotBlank;

public record DatosAutenticacion(
        @NotBlank String username,
        @NotBlank String password
) {
}
