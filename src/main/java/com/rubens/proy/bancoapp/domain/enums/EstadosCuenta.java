package com.rubens.proy.bancoapp.domain.enums;

public enum EstadosCuenta {

    ACTIVO("ACTIVO"),
    CERRADO("CERRADO");

    private final String descripcion;

    EstadosCuenta(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
