package com.rubens.proy.bancoapp.application.service;

import com.rubens.proy.bancoapp.application.dto.CuentaDtoRequest;
import com.rubens.proy.bancoapp.application.mapper.CuentaMapper;
import com.rubens.proy.bancoapp.application.port.in.GestionUseCase;
import com.rubens.proy.bancoapp.application.port.out.CuentaRepository;
import com.rubens.proy.bancoapp.application.port.out.ClienteRepository;
import com.rubens.proy.bancoapp.domain.enums.EstadosCuenta;
import com.rubens.proy.bancoapp.domain.model.Cliente;
import com.rubens.proy.bancoapp.domain.model.Cuenta;
import com.rubens.proy.bancoapp.application.dto.CuentaDtoResponse;
import com.rubens.proy.bancoapp.domain.util.GeneraIds;

import java.sql.Timestamp;


public class GestionBasicaServiceImpl implements GestionUseCase {

    private final CuentaRepository cuentaService;
    private final ClienteRepository clienteService;
    private final CuentaMapper  cuentaMapper;

    public GestionBasicaServiceImpl(CuentaRepository cuentaService, ClienteRepository clienteService, CuentaMapper cuentaMapper) {
        this.cuentaService = cuentaService;
        this.clienteService = clienteService;
        this.cuentaMapper = cuentaMapper;
    }

    @Override
    public CuentaDtoResponse crearCuenta(CuentaDtoRequest cuentaDtoRequest) {


        Cliente cliente = clienteService.buscarUserPorNombre(cuentaDtoRequest.getNombre());
        if (cliente == null) {
            throw new RuntimeException("Cliente no encontrado");
        }
        Cuenta cuenta = new Cuenta();
        cuenta.setSaldo(cuentaDtoRequest.getCantidad());
        cuenta.setEstado(EstadosCuenta.ACTIVO.getDescripcion());
        cuenta.setCliente(cliente);
        cuenta.setNumeroCuenta(GeneraIds.generarCodigo());
        //cuenta.setFechaCreacion(new Timestamp(System.currentTimeMillis()));

        return cuentaMapper.dominioToDto(cuentaService.crearCuenta(cuenta));
    }

    @Override
    public Double consultarSaldo(Long  idCuenta) {
        Cuenta cuenta = cuentaService.buscarCuenta(idCuenta);
        if (cuenta == null) {
            throw new RuntimeException("Cuenta no encontrado");
        }

        System.out.println("Consultando saldo2 : "+ cuenta.getSaldo());

        return cuenta.getSaldo();
    }
}
