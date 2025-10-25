package org.example.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CumparatorNotFound extends RuntimeException{
    public CumparatorNotFound() {
        super("Comanda nu a fost găsită!");
    }

    public CumparatorNotFound(String message) {
        super(message);
    }
    public CumparatorNotFound(String message, Throwable cause) {
        super(message, cause);
    }
}
