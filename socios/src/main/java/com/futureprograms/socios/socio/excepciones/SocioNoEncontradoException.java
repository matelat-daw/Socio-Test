package com.futureprograms.socios.socio.excepciones;

public class SocioNoEncontradoException extends RuntimeException {

    public SocioNoEncontradoException(Integer id) {
        super("No existe un socio con el id: " + id);
    }
}