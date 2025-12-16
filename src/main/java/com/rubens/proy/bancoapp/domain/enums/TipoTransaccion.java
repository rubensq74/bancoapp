package com.rubens.proy.bancoapp.domain.enums;

public enum TipoTransaccion {

    TRANSFERENCIA("TRANSFERENCIA"),
    DEPOSITO("DEPOSITO"),
    RETIRO("RETIRO");

    private final String descripcion;

    TipoTransaccion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getDescripcion() {
        return descripcion;
    }
}
