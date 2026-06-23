package com.futureprograms.socios.socio.excepciones;

public class SocioDuplicadoException extends RuntimeException {

    public SocioDuplicadoException(String dni_socio) {
        super("Ya existe un socio con el DNI: " + dni_socio);
    }
}