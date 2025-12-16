package com.rubens.proy.bancoapp.infraestructure.adapter.out.mapper;

import com.rubens.proy.bancoapp.domain.model.Cliente;
import com.rubens.proy.bancoapp.domain.model.Transaccion;
import com.rubens.proy.bancoapp.domain.entity.ClienteEntity;
import com.rubens.proy.bancoapp.domain.entity.TransaccionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransxJpaMapper {

    @Mapping(target = "fechaCreacion", ignore = true)
    Transaccion entityToDomain(TransaccionEntity entity);

    TransaccionEntity domainToEntity(Transaccion transaccion);
    ClienteEntity map(Cliente value);

}
