package com.rubens.proy.bancoapp.domain.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Timestamp;
import java.util.List;


@Entity
@Table(name = "cuenta")
@Data
public class CuentaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cuenta_id")
    private Long id;
    @Column(name = "numero_cuenta")
    private String numeroCuenta;
    private Double saldo;
    private String estado;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private Timestamp fechaCreacion;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion")
    private Timestamp fechaActualizacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    @OneToMany(mappedBy = "cuentaOrigen")
    private List<TransaccionEntity> transaccionesOrigen;

    @OneToMany(mappedBy = "cuentaDestino")
    private List<TransaccionEntity> transaccionesDestino;

    @Override
    public String toString() {
        return "CuentaEntity{" +
                "id=" + id +
                ", numeroCuenta='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                ", estado='" + estado + '\'' +
                ", cliente=" + cliente +
                ", transaccionesOrigen=" + transaccionesOrigen +
                ", transaccionesDestino=" + transaccionesDestino +
                '}';
    }
}
