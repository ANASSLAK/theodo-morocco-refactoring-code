package com.refactoring.service.domain.exception;

public class OrderNotFound extends RuntimeException {
    public OrderNotFound(Long id) {
        super("Order " + id + " was not found");
    }
}
