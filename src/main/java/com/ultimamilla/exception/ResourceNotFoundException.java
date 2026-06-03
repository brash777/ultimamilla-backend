package com.ultimamilla.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Excepción lanzada cuando un recurso solicitado no existe en MongoDB.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resource, String id) {
        super(resource + " con id '" + id + "' no encontrado");
    }

    public ResourceNotFoundException(String resource, String field, String value) {
        super(resource + " con " + field + " '" + value + "' no encontrado");
    }
}
