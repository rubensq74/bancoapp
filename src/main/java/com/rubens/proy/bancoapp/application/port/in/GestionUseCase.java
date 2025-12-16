package com.rubens.proy.bancoapp.application.port.in;

import com.rubens.proy.bancoapp.application.dto.CuentaDtoRequest;
import com.rubens.proy.bancoapp.application.dto.CuentaDtoResponse;

public interface GestionUseCase {
    public CuentaDtoResponse crearCuenta(CuentaDtoRequest cuentaDtoRequest);
    public Double consultarSaldo(Long idCuenta);
}
