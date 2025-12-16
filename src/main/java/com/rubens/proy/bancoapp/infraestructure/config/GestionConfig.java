package com.rubens.proy.bancoapp.infraestructure.config;

import com.rubens.proy.bancoapp.application.dto.CuentaDtoResponse;
import com.rubens.proy.bancoapp.application.mapper.CuentaMapper;
import com.rubens.proy.bancoapp.application.port.in.GestionUseCase;
import com.rubens.proy.bancoapp.application.port.out.ClienteRepository;
import com.rubens.proy.bancoapp.application.port.out.CuentaRepository;
import com.rubens.proy.bancoapp.application.service.GestionBasicaServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GestionConfig {

    @Bean
    public GestionUseCase gestionUseCase(CuentaRepository cuentaService, ClienteRepository clienteService,CuentaMapper cuentaMapper) {
        return new GestionBasicaServiceImpl(cuentaService,clienteService,cuentaMapper);
    }
}
