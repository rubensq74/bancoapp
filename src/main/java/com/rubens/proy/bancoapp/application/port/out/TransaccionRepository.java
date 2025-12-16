package com.rubens.proy.bancoapp.application.port.out;

import com.rubens.proy.bancoapp.domain.model.Transaccion;

public interface TransaccionRepository {

    Transaccion crearTransaccion (Transaccion transaccion);
    Transaccion buscarPorId (String transaccionId);
}
