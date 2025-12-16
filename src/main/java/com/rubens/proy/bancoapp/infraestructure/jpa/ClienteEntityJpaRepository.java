package com.rubens.proy.bancoapp.infraestructure.jpa;

import com.rubens.proy.bancoapp.domain.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteEntityJpaRepository extends JpaRepository<ClienteEntity, Long> {
    ClienteEntity findByNome(String nome);
}
