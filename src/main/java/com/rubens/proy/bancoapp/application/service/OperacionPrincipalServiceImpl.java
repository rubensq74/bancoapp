package com.rubens.proy.bancoapp.application.service;

import com.rubens.proy.bancoapp.application.dto.TransxDtoRequest;
import com.rubens.proy.bancoapp.application.dto.TransxDtoResponse;
import com.rubens.proy.bancoapp.application.dto.ValidaDtoReq;
import com.rubens.proy.bancoapp.application.mapper.TransxMapper;
import com.rubens.proy.bancoapp.application.port.in.NotificacionUseCase;
import com.rubens.proy.bancoapp.application.port.in.OperacionesUseCase;
import com.rubens.proy.bancoapp.application.port.out.CuentaRepository;
import com.rubens.proy.bancoapp.application.port.out.TransaccionRepository;
import com.rubens.proy.bancoapp.domain.enums.EstadoTransaccion;
import com.rubens.proy.bancoapp.domain.enums.TipoComision;
import com.rubens.proy.bancoapp.domain.enums.TipoTransaccion;
import com.rubens.proy.bancoapp.domain.exception.CuentaNotFoundException;
import com.rubens.proy.bancoapp.domain.exception.TransactionSaldoInsuficienteException;
import com.rubens.proy.bancoapp.domain.model.Cuenta;
import com.rubens.proy.bancoapp.domain.model.Transaccion;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OperacionPrincipalServiceImpl implements OperacionesUseCase {

    private final CuentaRepository cuentaService;
    private final TransaccionRepository transaccionService;
    private final NotificacionUseCase notificacionService;
    private final TransxMapper transxMapper;


    public OperacionPrincipalServiceImpl(CuentaRepository cuentaService,
                                         TransaccionRepository transaccionService, NotificacionUseCase notificacionService,
                                         TransxMapper transxMapper) {
        this.cuentaService = cuentaService;
        this.transaccionService = transaccionService;
        this.notificacionService = notificacionService;
        this.transxMapper = transxMapper;
    }

    @Override
    @Transactional
    public TransxDtoResponse transferir(TransxDtoRequest transxDtoReq) {
        Cuenta cuentaOrigen = cuentaService.buscarCuenta( transxDtoReq.getCuentaOrigenId());

        if (cuentaOrigen == null) {
            throw new CuentaNotFoundException("Cuenta origen no encontrada");
        }

       if (cuentaOrigen.getSaldo() <= (transxDtoReq.getMontoTransferir() +  TipoComision.CINCO_SOLES.getMonto())){
           throw new TransactionSaldoInsuficienteException("Saldo insuficiente para transferir");

       }
       // actualizo el monto del emisor adicionaldo la comision
        cuentaOrigen.setSaldo(cuentaOrigen.getSaldo() - (transxDtoReq.getMontoTransferir() +  TipoComision.CINCO_SOLES.getMonto()));

        Cuenta cuentaDestino = cuentaService.buscarCuenta(transxDtoReq.getCuentaDestinoId());
        if (cuentaDestino == null) {
            throw new CuentaNotFoundException("Cuenta destino no encontrada");
        }
        cuentaDestino.setSaldo(cuentaDestino.getSaldo()+ transxDtoReq.getMontoTransferir());

        cuentaService.crearCuenta(cuentaOrigen);
        cuentaService.crearCuenta(cuentaDestino);

        // registro de la transaccion
        Transaccion transaccion =  new Transaccion();
        transaccion.setCuentaOrigen(cuentaOrigen);
        transaccion.setCuentaDestino(cuentaDestino);
        transaccion.setMonto(transxDtoReq.getMontoTransferir());
        transaccion.setComision(TipoComision.CINCO_SOLES.getMonto());
        transaccion.setTipo(TipoTransaccion.TRANSFERENCIA.getDescripcion());
        transaccion.setEstado(EstadoTransaccion.PENDIENTE.getDescripcion());
        if (transxDtoReq.getDescripcion().isPresent()) {
            transaccion.setDescripcion(String.valueOf(transxDtoReq.getDescripcion()));
        }

        return transxMapper.domainToDto(transaccionService.crearTransaccion(transaccion));
    }

    @Override
    public Boolean validarSaldoSuficiente(ValidaDtoReq validaDtoReq) {
        Cuenta cuenta = cuentaService.buscarCuenta(validaDtoReq.getCuenta());
        if (cuenta == null) {
            throw new RuntimeException("Cuenta no encontrada");
        }

        return cuenta.getSaldo() > validaDtoReq.getMonto();
    }
}
