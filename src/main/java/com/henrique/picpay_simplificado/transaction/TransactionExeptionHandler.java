package com.henrique.picpay_simplificado.transaction;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class TransactionExeptionHandler {

    @ExceptionHandler(InvalidTransactionExeption.class)
    public ResponseEntity<Object> handle(InvalidTransactionExeption e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
