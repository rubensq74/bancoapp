package com.rubens.proy.bancoapp.application.mapper;

import com.rubens.proy.bancoapp.application.dto.TransxDtoResponse;
import com.rubens.proy.bancoapp.domain.model.Transaccion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransxMapper {
    TransxDtoResponse domainToDto(Transaccion transaccion);
}
