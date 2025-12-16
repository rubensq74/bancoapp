package com.rubens.proy.bancoapp.application.mapper;

import com.rubens.proy.bancoapp.application.dto.CuentaDtoRequest;
import com.rubens.proy.bancoapp.application.dto.CuentaDtoResponse;
import com.rubens.proy.bancoapp.domain.model.Cuenta;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CuentaMapper {

    @Mapping(target = "cliente", ignore = true)
    CuentaDtoResponse dominioToDto(Cuenta cuenta);
}
