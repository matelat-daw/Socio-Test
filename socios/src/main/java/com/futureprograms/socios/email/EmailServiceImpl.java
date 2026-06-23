package com.futureprograms.socios.email;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;
import com.futureprograms.socios.socio.Socio;
import com.futureprograms.socios.socio.SocioRepository;

@Service
public class EmailServiceImpl implements EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailServiceImpl.class);
    private final SocioRepository socio_repository;
    private final JavaMailSender java_mail_sender;
    private final String email_origen;

    public EmailServiceImpl(
            SocioRepository socio_repository,
            JavaMailSender java_mail_sender,
            @Value("${spring.mail.username:}") String email_origen
    ) {
        this.socio_repository = socio_repository;
        this.java_mail_sender = java_mail_sender;
        this.email_origen = email_origen;
    }

    @Override
    public EnviarEmailSociosResponseDTO enviar_email_a_socios(
            EnviarEmailSociosRequestDTO email_request
    ) {
        validar_configuracion_email();

        List<Socio> socios = socio_repository.findAll();
        List<String> errores = new ArrayList<>();
        int destinatarios_con_correo = 0;
        int correos_enviados = 0;
        int correos_omitidos = 0;

        for (Socio socio : socios) {
            String destinatario = socio.getCorreo_electronico();

            if (!StringUtils.hasText(destinatario)) {
                correos_omitidos++;
                continue;
            }

            destinatarios_con_correo++;

            try {
                enviar_email_individual(
                        destinatario.trim(),
                        email_request.asunto(),
                        email_request.mensaje()
                );
                correos_enviados++;
            } catch (MailException ex) {
                errores.add(construir_detalle_error(socio, ex));
                log.warn("No se pudo enviar el correo al socio con id {}", socio.getId(), ex);
            }
        }

        return new EnviarEmailSociosResponseDTO(
                construir_mensaje_respuesta(socios.size(), destinatarios_con_correo, correos_enviados, errores.size()),
                socios.size(),
                destinatarios_con_correo,
                correos_enviados,
                correos_omitidos,
                errores.size(),
                List.copyOf(errores)
        );
    }

    private void validar_configuracion_email() {
        if (!StringUtils.hasText(email_origen)) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No hay una cuenta de Gmail configurada en la aplicación para enviar correos."
            );
        }
    }

    private void enviar_email_individual(
            String destinatario,
            String asunto,
            String mensaje
    ) {
        SimpleMailMessage email = new SimpleMailMessage();
        email.setFrom(email_origen);
        email.setTo(destinatario);
        email.setSubject(asunto);
        email.setText(mensaje);

        java_mail_sender.send(email);
    }

    private String construir_detalle_error(Socio socio, MailException ex) {
        return "No se pudo enviar a %s <%s>: %s".formatted(
                socio.getNombre_apellido(),
                socio.getCorreo_electronico(),
                ex.getMessage()
        );
    }

    private String construir_mensaje_respuesta(
            int total_socios,
            int destinatarios_con_correo,
            int correos_enviados,
            int correos_fallidos
    ) {
        if (total_socios == 0) {
            return "No hay socios registrados para enviar correos.";
        }

        if (destinatarios_con_correo == 0) {
            return "No se encontraron socios con correo electrónico cargado.";
        }

        if (correos_fallidos == 0) {
            return "Se enviaron los correos correctamente a todos los socios con email registrado.";
        }

        if (correos_enviados == 0) {
            return "No se pudo enviar ningún correo. Revisa la configuración o las direcciones registradas.";
        }

        return "El envío finalizó con resultados parciales.";
    }
}