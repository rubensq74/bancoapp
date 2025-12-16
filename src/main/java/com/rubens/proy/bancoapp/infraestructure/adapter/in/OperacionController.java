package com.rubens.proy.bancoapp.infraestructure.adapter.in;

import com.rubens.proy.bancoapp.application.dto.TransxDtoRequest;
import com.rubens.proy.bancoapp.application.dto.TransxDtoResponse;
import com.rubens.proy.bancoapp.application.dto.ValidaDtoReq;
import com.rubens.proy.bancoapp.application.port.in.OperacionesUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/operacion")
public class OperacionController {
    private final OperacionesUseCase operacionesUseCase;

    public OperacionController(OperacionesUseCase operacionesUseCase) {
        this.operacionesUseCase = operacionesUseCase;
    }

    @PostMapping("/transfiere")
    ResponseEntity<TransxDtoResponse> transferir(@RequestBody  TransxDtoRequest transxDtoRequest) {

        return ResponseEntity.ok(operacionesUseCase.transferir(transxDtoRequest));
    }

    @GetMapping("/valida")
    ResponseEntity<Boolean> validarSaldoSuficiente(@RequestBody ValidaDtoReq validaDtoReq) {

        return ResponseEntity.ok(operacionesUseCase.validarSaldoSuficiente(validaDtoReq));
    }



}
