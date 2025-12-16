package com.rubens.proy.bancoapp.application.port.in;

import com.rubens.proy.bancoapp.application.dto.TransxDtoRequest;
import com.rubens.proy.bancoapp.application.dto.TransxDtoResponse;
import com.rubens.proy.bancoapp.application.dto.ValidaDtoReq;


import java.util.Optional;

public interface OperacionesUseCase {
    TransxDtoResponse transferir(TransxDtoRequest transxDtoRequest);
    Boolean validarSaldoSuficiente(ValidaDtoReq validaDtoReq);
}
