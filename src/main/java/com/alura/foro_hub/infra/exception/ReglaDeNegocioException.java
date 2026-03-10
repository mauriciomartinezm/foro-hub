package com.alura.foro_hub.infra.exception;

public class ReglaDeNegocioException extends RuntimeException {

    public ReglaDeNegocioException(String message) {
        super(message);
    }
}
