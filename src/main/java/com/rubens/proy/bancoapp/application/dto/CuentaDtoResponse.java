package com.rubens.proy.bancoapp.application.dto;

import com.rubens.proy.bancoapp.domain.model.Cliente;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
public class CuentaDtoResponse {
    private String id;
    private String numeroCuenta;
    private Double saldo;
    private String estado;
    private Cliente cliente;
    private Timestamp fechaCreacion;
    private Timestamp fechaActualizacion;

}
