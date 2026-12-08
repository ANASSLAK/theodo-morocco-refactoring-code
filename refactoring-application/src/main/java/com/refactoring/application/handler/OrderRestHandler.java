package com.refactoring.application.handler;

import com.refactoring.service.domain.exception.OrderNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
class OrderRestHandler {

    @ExceptionHandler(OrderNotFound.class)
    ProblemDetail orderNotFound(OrderNotFound exception) {

        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());

    }

}
