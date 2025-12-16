package com.rubens.proy.bancoapp.domain.enums;

public enum EstadoTransaccion {
    PENDIENTE("PENDIENTE"),
    COMPLETADA("COMPLETADA"),
    FALLIDA("FALLIDA"),
    CANCELADA("CANCELADA");


    private final String descripcion;

    EstadoTransaccion(String descripcion){
        this.descripcion = descripcion;
    }
    public String getDescripcion() {
        return descripcion;
    }

}
