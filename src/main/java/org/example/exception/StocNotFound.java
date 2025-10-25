package org.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class StocNotFound extends RuntimeException{
    public StocNotFound() {
        super("Stoc negăsit!");
}

    public StocNotFound(String message) {
        super(message);
    }

    public StocNotFound(String message, Throwable cause) {
        super(message, cause);
    }
}
