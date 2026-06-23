package com.futureprograms.socios.socio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.futureprograms.socios.socio.dto.SocioRequestDTO;
import com.futureprograms.socios.socio.dto.SocioResponseDTO;
import com.futureprograms.socios.socio.excepciones.SocioDuplicadoException;
import com.futureprograms.socios.socio.excepciones.SocioNoEncontradoException;

@Service
@Transactional
public class SocioServiceImpl implements SocioService {

    private final SocioRepository socio_repository;

    public SocioServiceImpl(SocioRepository socio_repository) {
        this.socio_repository = socio_repository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SocioResponseDTO> listar_socios(
            String busqueda,
            Pageable pageable
    ) {
        return socio_repository.buscar_activos(busqueda, pageable)
                .map(this::convertir_a_response);
    }

    @Override
    @Transactional(readOnly = true)
    public SocioResponseDTO obtener_socio_por_id(Integer id) {
        Socio socio = buscar_socio_por_id(id);

        return convertir_a_response(socio);
    }

    @Override
    public SocioResponseDTO crear_socio(SocioRequestDTO socio_request) {
        validar_dni_unico(socio_request.dni_socio(), null);

        Socio socio = Socio.builder()
                .nombre_apellido(socio_request.nombre_apellido())
                .dni_socio(socio_request.dni_socio())
                .correo_electronico(socio_request.correo_electronico())
                .telefono(socio_request.telefono())
                .poblacion(socio_request.poblacion())
                .cod_postal(socio_request.cod_postal())
                .observaciones(socio_request.observaciones())
                .activo(true)
                .build();

        Socio socio_guardado = socio_repository.save(socio);

        return convertir_a_response(socio_guardado);
    }

    @Override
    public SocioResponseDTO actualizar_socio(
            Integer id,
            SocioRequestDTO socio_request
    ) {
        Socio socio = buscar_socio_por_id(id);

        validar_dni_unico(socio_request.dni_socio(), id);

        socio.setNombre_apellido(socio_request.nombre_apellido());
        socio.setDni_socio(socio_request.dni_socio());
        socio.setCorreo_electronico(socio_request.correo_electronico());
        socio.setTelefono(socio_request.telefono());
        socio.setPoblacion(socio_request.poblacion());
        socio.setCod_postal(socio_request.cod_postal());
        socio.setObservaciones(socio_request.observaciones());

        Socio socio_actualizado = socio_repository.save(socio);

        return convertir_a_response(socio_actualizado);
    }

    @Override
    public void cambiar_estado(Integer id, boolean activo) {
        Socio socio = buscar_socio_por_id(id);

        socio.setActivo(activo);

        socio_repository.save(socio);
    }

    @Override
    public void dar_baja_socio(Integer id) {
        Socio socio = buscar_socio_por_id(id);

        socio.setActivo(false);

        socio_repository.save(socio);
    }

    private Socio buscar_socio_por_id(Integer id) {
        return socio_repository.findById(id)
                .orElseThrow(() -> new SocioNoEncontradoException(id));
    }

    private void validar_dni_unico(String dni_socio, Integer id) {
        boolean existe_dni = socio_repository.existe_otro_socio_con_dni(
                dni_socio,
                id
        );

        if (existe_dni) {
            throw new SocioDuplicadoException(dni_socio);
        }
    }

    private SocioResponseDTO convertir_a_response(Socio socio) {
        return new SocioResponseDTO(
                socio.getId(),
                socio.getNombre_apellido(),
                socio.getDni_socio(),
                socio.getCorreo_electronico(),
                socio.getTelefono(),
                socio.getPoblacion(),
                socio.getCod_postal(),
                socio.getObservaciones(),
                socio.isActivo()
        );
    }
}