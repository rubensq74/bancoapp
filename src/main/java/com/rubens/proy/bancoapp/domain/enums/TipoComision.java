package com.rubens.proy.bancoapp.domain.enums;

public enum TipoComision {

    CINCO_SOLES(5.0),
    SIETE_SOLES(7.0),
    SIETE_CINCUENTA_SOLES(7.5);

    private final Double monto;

    TipoComision(Double monto) {
        this.monto = monto;
    }
    public Double getMonto() {
        return monto;
    }
}
