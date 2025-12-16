package com.rubens.proy.bancoapp.application.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ValidaDtoReq {
    private Long cuenta;
    private Double monto;
}
