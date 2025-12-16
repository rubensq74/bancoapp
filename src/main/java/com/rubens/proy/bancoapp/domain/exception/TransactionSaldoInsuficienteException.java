package com.rubens.proy.bancoapp.domain.exception;

public class TransactionSaldoInsuficienteException extends IllegalArgumentException {
    public TransactionSaldoInsuficienteException(String message) {
        super(message);
    }
}
