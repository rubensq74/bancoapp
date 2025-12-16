package com.rubens.proy.bancoapp.application.port.out;

import com.rubens.proy.bancoapp.domain.model.Cliente;

public interface ClienteRepository {

    Cliente buscarUserPorNombre(String nombre);
}
