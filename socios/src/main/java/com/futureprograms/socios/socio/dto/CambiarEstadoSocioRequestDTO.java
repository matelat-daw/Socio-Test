package com.futureprograms.socios.socio.dto;

import jakarta.validation.constraints.NotNull;

public record CambiarEstadoSocioRequestDTO(

        @NotNull(message = "El estado activo es obligatorio")
        Boolean activo
) {
}