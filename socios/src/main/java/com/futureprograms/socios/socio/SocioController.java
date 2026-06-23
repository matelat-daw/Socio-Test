package com.futureprograms.socios.socio;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import com.futureprograms.socios.socio.dto.CambiarEstadoSocioRequestDTO;
import com.futureprograms.socios.socio.dto.SocioRequestDTO;
import com.futureprograms.socios.socio.dto.SocioResponseDTO;
import java.net.URI;

@RestController
@RequestMapping("/api/socios")
@RequiredArgsConstructor
public class SocioController {

    private final SocioService socio_service;

    @GetMapping
    public ResponseEntity<Page<SocioResponseDTO>> listar_socios(
            @RequestParam(required = false) String busqueda,
            @PageableDefault(size = 20, sort = "nombre_apellido") Pageable pageable
    ) {
        Page<SocioResponseDTO> socios = socio_service.listar_socios(
                busqueda,
                pageable
        );

        return ResponseEntity.ok(socios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SocioResponseDTO> obtener_socio_por_id(
            @PathVariable Integer id
    ) {
        SocioResponseDTO socio = socio_service.obtener_socio_por_id(id);

        return ResponseEntity.ok(socio);
    }

    @PostMapping
    public ResponseEntity<SocioResponseDTO> crear_socio(
            @Valid @RequestBody SocioRequestDTO socio_request
    ) {
        SocioResponseDTO socio_creado = socio_service.crear_socio(socio_request);

        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(socio_creado.id())
                .toUri();

        return ResponseEntity
                .created(ubicacion)
                .body(socio_creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SocioResponseDTO> actualizar_socio(
            @PathVariable Integer id,
            @Valid @RequestBody SocioRequestDTO socio_request
    ) {
        SocioResponseDTO socio_actualizado = socio_service.actualizar_socio(
                id,
                socio_request
        );

        return ResponseEntity.ok(socio_actualizado);
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> cambiar_estado(
            @PathVariable Integer id,
            @Valid @RequestBody CambiarEstadoSocioRequestDTO estado_request
    ) {
        socio_service.cambiar_estado(id, estado_request.activo());

        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> dar_baja_socio(
            @PathVariable Integer id
    ) {
        socio_service.dar_baja_socio(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}