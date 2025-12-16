package com.rubens.proy.bancoapp.infraestructure.adapter.out;

import com.rubens.proy.bancoapp.application.port.out.ClienteRepository;
import com.rubens.proy.bancoapp.domain.model.Cliente;
import com.rubens.proy.bancoapp.infraestructure.adapter.out.mapper.ClienteJpaMapper;
import com.rubens.proy.bancoapp.domain.entity.ClienteEntity;
import com.rubens.proy.bancoapp.infraestructure.jpa.ClienteEntityJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class ClienteRepositoryImpl implements ClienteRepository {

    final ClienteEntityJpaRepository clienteJpaRepository;
    final ClienteJpaMapper clienteMapper;

    public ClienteRepositoryImpl(ClienteEntityJpaRepository clienteJpaRepository,  ClienteJpaMapper clienteMapper) {
        this.clienteJpaRepository = clienteJpaRepository;
        this.clienteMapper = clienteMapper;
    }

    @Override
    public Cliente buscarUserPorNombre(String nombre) {
        ClienteEntity clienteEntity = clienteJpaRepository.findByNome(nombre);
        return clienteMapper.entityToDomain(clienteEntity);
    }
}
