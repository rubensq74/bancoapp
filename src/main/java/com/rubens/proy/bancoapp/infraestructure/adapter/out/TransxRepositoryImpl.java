package com.rubens.proy.bancoapp.infraestructure.adapter.out;

import com.rubens.proy.bancoapp.application.port.out.TransaccionRepository;
import com.rubens.proy.bancoapp.domain.model.Transaccion;
import com.rubens.proy.bancoapp.infraestructure.adapter.out.mapper.TransxJpaMapper;
import com.rubens.proy.bancoapp.domain.entity.TransaccionEntity;
import com.rubens.proy.bancoapp.infraestructure.jpa.TranxEntityJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class TransxRepositoryImpl  implements TransaccionRepository {

    private final TranxEntityJpaRepository transxEntityJpaRepository;
    private final TransxJpaMapper transxMapper;

    TransxRepositoryImpl(TranxEntityJpaRepository transxEntityJpaRepository,  TransxJpaMapper transxMapper) {
        this.transxEntityJpaRepository = transxEntityJpaRepository;
        this.transxMapper = transxMapper;
    }

    @Override
    public Transaccion crearTransaccion(Transaccion transaccion) {
        TransaccionEntity entity = transxMapper.domainToEntity(transaccion);
        TransaccionEntity transaccionSaved = transxEntityJpaRepository.save(entity);
        return transxMapper.entityToDomain(transaccionSaved);
    }

    @Override
    public Transaccion buscarPorId(String transaccionId) {
        return null;
    }
}
