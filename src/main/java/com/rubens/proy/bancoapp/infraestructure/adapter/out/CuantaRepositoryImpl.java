package com.rubens.proy.bancoapp.infraestructure.adapter.out;

import com.rubens.proy.bancoapp.application.port.out.CuentaRepository;
import com.rubens.proy.bancoapp.domain.model.Cuenta;
import com.rubens.proy.bancoapp.infraestructure.adapter.out.mapper.CuentaJpaMapper;
import com.rubens.proy.bancoapp.domain.entity.CuentaEntity;
import com.rubens.proy.bancoapp.infraestructure.jpa.CuentaEntityJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public class CuantaRepositoryImpl implements CuentaRepository {

    private final CuentaEntityJpaRepository cuentaRepository;
    private final CuentaJpaMapper cuentaMapper;

    public CuantaRepositoryImpl(CuentaEntityJpaRepository cuentaRepository, CuentaJpaMapper cuentaMapper) {
        this.cuentaRepository = cuentaRepository;
        this.cuentaMapper = cuentaMapper;
    }
    @Override
    public Cuenta crearCuenta(Cuenta cuenta) {
        CuentaEntity cuentaEntity = cuentaRepository.save(cuentaMapper.domainToEntity(cuenta));
        return cuentaMapper.entityToDomain(cuentaEntity);
    }

    @Override
    public Cuenta buscarCuenta(Long cuentaId) {

        CuentaEntity cuentaEntity = cuentaRepository.findById(cuentaId).orElse(null);
        if(cuentaEntity==null) {
            throw new RuntimeException("Cuenta no encontrada");
        }
        System.out.println("consulta saldo1 : "+ cuentaEntity.getSaldo());
        return cuentaMapper.entityToDomain(cuentaEntity);
    }
}
