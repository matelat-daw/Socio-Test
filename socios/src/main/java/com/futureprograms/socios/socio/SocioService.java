package com.futureprograms.socios.socio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.futureprograms.socios.socio.dto.SocioRequestDTO;
import com.futureprograms.socios.socio.dto.SocioResponseDTO;

public interface SocioService {

    Page<SocioResponseDTO> listar_socios(
            String busqueda,
            Pageable pageable
    );

    SocioResponseDTO obtener_socio_por_id(Integer id);

    SocioResponseDTO crear_socio(SocioRequestDTO socio_request);

    SocioResponseDTO actualizar_socio(
            Integer id,
            SocioRequestDTO socio_request
    );

    void cambiar_estado(Integer id, boolean activo);

    void dar_baja_socio(Integer id);
}