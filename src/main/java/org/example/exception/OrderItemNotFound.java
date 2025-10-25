package org.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class OrderItemNotFound extends RuntimeException{
    public OrderItemNotFound() {
        super("OrderItem negasit!");
    }
    public OrderItemNotFound(String message) {
        super(message);
    }

    public OrderItemNotFound(String message, Throwable cause) {
        super(message, cause);
    }
}
