package com.rubens.proy.bancoapp.infraestructure.adapter.out.mapper;

import com.rubens.proy.bancoapp.domain.model.Cliente;
import com.rubens.proy.bancoapp.domain.entity.ClienteEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClienteJpaMapper {
    @Mapping(target = "cuentas", ignore = true)
    Cliente entityToDomain(ClienteEntity entity);
    ClienteEntity domainToEntity(Cliente cliente);

}
