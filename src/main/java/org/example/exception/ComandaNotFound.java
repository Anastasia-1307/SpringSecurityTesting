package org.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ComandaNotFound extends RuntimeException{
    public ComandaNotFound() {
        super("Comanda nu a fost găsită!");
    }

    public ComandaNotFound(String message) {
        super(message);
    }

    public ComandaNotFound(String message, Throwable cause) {
        super(message, cause);
    }
}
