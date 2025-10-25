package org.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CarteNotFound extends RuntimeException {

    public CarteNotFound() {
        super("Cartea nu a fost găsită!");
    }

    public CarteNotFound(String message) {
        super(message);
    }

    public CarteNotFound(String message, Throwable cause) {
        super(message, cause);
    }
}
