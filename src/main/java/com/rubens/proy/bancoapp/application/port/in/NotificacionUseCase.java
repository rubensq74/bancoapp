package com.rubens.proy.bancoapp.application.port.in;

import com.rubens.proy.bancoapp.domain.model.Transaccion;

public interface NotificacionUseCase {
    void notificarTransferencia(String  transaccionId);

}
