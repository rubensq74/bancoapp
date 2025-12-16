package com.rubens.proy.bancoapp.infraestructure.jpa;

import com.rubens.proy.bancoapp.domain.entity.CuentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuentaEntityJpaRepository extends JpaRepository<CuentaEntity, Long> {
    CuentaEntity findByNumeroCuenta(String numeroCuenta);
}
