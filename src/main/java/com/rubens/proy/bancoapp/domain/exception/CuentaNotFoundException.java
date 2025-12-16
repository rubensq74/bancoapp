package com.rubens.proy.bancoapp.domain.exception;

public class CuentaNotFoundException extends IllegalStateException {
    public CuentaNotFoundException(String message) {
        super(message);
    }
}
