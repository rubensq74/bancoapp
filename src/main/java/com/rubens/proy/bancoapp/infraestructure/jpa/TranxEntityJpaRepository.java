package com.rubens.proy.bancoapp.infraestructure.jpa;

import com.rubens.proy.bancoapp.domain.entity.TransaccionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TranxEntityJpaRepository extends JpaRepository<TransaccionEntity, Long> {
}
