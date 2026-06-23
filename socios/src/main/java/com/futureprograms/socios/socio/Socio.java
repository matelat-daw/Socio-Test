package com.futureprograms.socios.socio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "socio",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "dni_socio_UNIQUE",
                        columnNames = "dni_socio"
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre_apellido", length = 200)
    private String nombre_apellido;

    @Column(name = "dni_socio", length = 15, unique = true)
    private String dni_socio;

    @Column(name = "correo_electronico", length = 50)
    private String correo_electronico;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "poblacion", length = 100)
    private String poblacion;

    @Column(name = "cod_postal", length = 7)
    private String cod_postal;

    @Column(name = "observaciones", length = 250)
    private String observaciones;

    @Builder.Default
    @Column(name = "activo", nullable = false)
    private boolean activo = true;
}