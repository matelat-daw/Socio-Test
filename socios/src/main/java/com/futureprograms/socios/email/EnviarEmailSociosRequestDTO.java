package com.futureprograms.socios.email;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EnviarEmailSociosRequestDTO(

        @NotBlank(message = "El asunto es obligatorio")
        @Size(max = 120, message = "El asunto no puede superar 120 caracteres")
        String asunto,

        @NotBlank(message = "El mensaje es obligatorio")
        @Size(max = 5000, message = "El mensaje no puede superar 5000 caracteres")
        String mensaje
) {
}