package com.henrique.picpay_simplificado.auth;

public class UnauthorizedTransactionExeption extends RuntimeException {
    public UnauthorizedTransactionExeption(String message) {
        super(message);
    }
}
