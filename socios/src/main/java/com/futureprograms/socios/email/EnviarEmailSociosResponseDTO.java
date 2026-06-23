package com.futureprograms.socios.email;

import java.util.List;

public record EnviarEmailSociosResponseDTO(
        String mensaje,
        int total_socios,
        int destinatarios_con_correo,
        int correos_enviados,
        int correos_omitidos,
        int correos_fallidos,
        List<String> errores
) {
}