package com.futureprograms.socios.socio.dto;

public record SocioResponseDTO(
        Integer id,
        String nombre_apellido,
        String dni_socio,
        String correo_electronico,
        String telefono,
        String poblacion,
        String cod_postal,
        String observaciones,
        boolean activo
) {
}