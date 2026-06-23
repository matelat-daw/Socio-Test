package com.futureprograms.socios.email;

public interface EmailService {

    EnviarEmailSociosResponseDTO enviar_email_a_socios(
            EnviarEmailSociosRequestDTO email_request
    );
}