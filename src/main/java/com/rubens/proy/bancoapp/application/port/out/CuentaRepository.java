package com.rubens.proy.bancoapp.application.port.out;

import com.rubens.proy.bancoapp.domain.model.Cliente;
import com.rubens.proy.bancoapp.domain.model.Cuenta;

public interface CuentaRepository {

    Cuenta crearCuenta(Cuenta cuenta);
    Cuenta buscarCuenta(Long cuentaId);
}
