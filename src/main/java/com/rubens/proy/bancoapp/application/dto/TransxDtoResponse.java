package com.rubens.proy.bancoapp.application.dto;

import com.rubens.proy.bancoapp.domain.model.Cuenta;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@Data
@NoArgsConstructor
public class TransxDtoResponse {
    private Long id;
    private Cuenta cuentaOrigen;
    private Cuenta cuentaDestino;
    private Double monto;
    private Double comision;
    private String tipo;
    private String estado;
    private String descripcion;
    private Timestamp fechaCreacion;

}
