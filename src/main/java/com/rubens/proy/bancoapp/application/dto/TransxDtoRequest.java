package com.rubens.proy.bancoapp.application.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

@Data
@NoArgsConstructor
public class TransxDtoRequest {
    private Long cuentaOrigenId;
    private Long cuentaDestinoId;
    private Double montoTransferir;
    private Optional<String> descripcion;
}
