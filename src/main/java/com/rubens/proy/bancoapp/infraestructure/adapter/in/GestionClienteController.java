package com.rubens.proy.bancoapp.infraestructure.adapter.in;

import com.rubens.proy.bancoapp.application.port.in.GestionUseCase;
import com.rubens.proy.bancoapp.application.dto.CuentaDtoRequest;
import com.rubens.proy.bancoapp.application.dto.CuentaDtoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gestion")
public class GestionClienteController {

    private final GestionUseCase gestionUseCase;

    public GestionClienteController(GestionUseCase gestionUseCase) {
        this.gestionUseCase = gestionUseCase;
    }


    @PostMapping("/cuenta")
    public ResponseEntity<CuentaDtoResponse> creaCuenta(@RequestBody CuentaDtoRequest cuentaDtoReq) {

        return ResponseEntity.ok(
                this.gestionUseCase.crearCuenta(cuentaDtoReq)
        );
    }

    @GetMapping("/saldo/{id}")
    public ResponseEntity<?> consultSaldo(@PathVariable("id") Long idCuenta) {
        return ResponseEntity.ok(this.gestionUseCase.consultarSaldo(idCuenta));
    }
}
