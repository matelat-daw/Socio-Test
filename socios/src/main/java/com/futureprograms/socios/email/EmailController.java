package com.futureprograms.socios.email;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
public class EmailController {

    private final EmailService email_service;

    @PostMapping("/socios")
    public ResponseEntity<EnviarEmailSociosResponseDTO> enviar_email_a_socios(
            @Valid @RequestBody EnviarEmailSociosRequestDTO email_request
    ) {
        EnviarEmailSociosResponseDTO response = email_service.enviar_email_a_socios(email_request);

        return ResponseEntity.ok(response);
    }
}