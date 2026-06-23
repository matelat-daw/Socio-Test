package com.futureprograms.socios.socio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SocioRepository extends JpaRepository<Socio, Integer> {

    @Query("""
            SELECT socio
            FROM Socio socio
            WHERE socio.activo = true
            AND (
                :busqueda IS NULL
                OR :busqueda = ''
                OR LOWER(socio.nombre_apellido) LIKE LOWER(CONCAT('%', :busqueda, '%'))
                OR LOWER(socio.dni_socio) LIKE LOWER(CONCAT('%', :busqueda, '%'))
                OR LOWER(socio.correo_electronico) LIKE LOWER(CONCAT('%', :busqueda, '%'))
            )
            """)
    Page<Socio> buscar_activos(
            @Param("busqueda") String busqueda,
            Pageable pageable
    );

    @Query("""
            SELECT CASE WHEN COUNT(socio) > 0 THEN true ELSE false END
            FROM Socio socio
            WHERE socio.dni_socio = :dni_socio
            AND (
                :id IS NULL
                OR socio.id <> :id
            )
            """)
    boolean existe_otro_socio_con_dni(
            @Param("dni_socio") String dni_socio,
            @Param("id") Integer id
    );
}