package com.rubens.proy.bancoapp.infraestructure.adapter.out.mapper;


import com.rubens.proy.bancoapp.domain.model.Cuenta;
import com.rubens.proy.bancoapp.domain.model.Transaccion;
import com.rubens.proy.bancoapp.domain.entity.CuentaEntity;

import com.rubens.proy.bancoapp.domain.entity.TransaccionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ClienteJpaMapper.class})
public interface CuentaJpaMapper {

    @Mapping(target = "transaccionesOrigen",ignore = true)
    @Mapping(target = "transaccionesDestino",ignore = true)
    Cuenta entityToDomain(CuentaEntity entity);
    Transaccion entityToTransxDomain(TransaccionEntity entity);
    CuentaEntity domainToEntity(Cuenta cuenta);

}
