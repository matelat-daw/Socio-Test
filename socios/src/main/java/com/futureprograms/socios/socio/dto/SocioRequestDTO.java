package com.futureprograms.socios.socio.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SocioRequestDTO(

        @NotBlank(message = "El nombre y apellidos es obligatorio")
        @Size(max = 200, message = "El nombre y apellidos no puede superar 200 caracteres")
        String nombre_apellido,

        @NotBlank(message = "El DNI es obligatorio")
        @Size(max = 15, message = "El DNI no puede superar 15 caracteres")
        String dni_socio,

        @NotBlank(message = "El correo electrónico es obligatorio")
        @Email(message = "El correo electrónico no tiene un formato válido")
        @Size(max = 50, message = "El correo electrónico no puede superar 50 caracteres")
        String correo_electronico,

        @NotBlank(message = "El teléfono es obligatorio")
        @Size(max = 20, message = "El teléfono no puede superar 20 caracteres")
        String telefono,

        @NotBlank(message = "La población es obligatoria")
        @Size(max = 100, message = "La población no puede superar 100 caracteres")
        String poblacion,

        @NotBlank(message = "El código postal es obligatorio")
        @Size(max = 7, message = "El código postal no puede superar 7 caracteres")
        String cod_postal,

        @Size(max = 250, message = "Las observaciones no pueden superar 250 caracteres")
        String observaciones
) {
}