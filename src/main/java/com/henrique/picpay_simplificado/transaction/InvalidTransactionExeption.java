package com.henrique.picpay_simplificado.transaction;

public class InvalidTransactionExeption extends RuntimeException {
    public InvalidTransactionExeption(String message) {
        super(message);
    }
}
