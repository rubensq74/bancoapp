package com.rubens.proy.bancoapp.application.service;

import com.rubens.proy.bancoapp.application.port.in.NotificacionUseCase;
import com.rubens.proy.bancoapp.application.port.out.TransaccionRepository;
import com.rubens.proy.bancoapp.domain.model.Cliente;
import com.rubens.proy.bancoapp.domain.model.Transaccion;
import org.springframework.stereotype.Service;

@Service
public class NotificacionServiceImpl implements NotificacionUseCase {
    TransaccionRepository transaccionService;

    NotificacionServiceImpl( TransaccionRepository transaccionService) {
        this.transaccionService = transaccionService;

    }

    @Override
    public void notificarTransferencia(String transaccionId) {
        Transaccion transaccion = transaccionService.buscarPorId(transaccionId);
        Cliente receptor = transaccion.getCuentaDestino().getCliente();
        System.out.println("Notificando transaccion: %s al usuario con email : %s  "
                .formatted(transaccionId, receptor.getEmail()));
    }
}
