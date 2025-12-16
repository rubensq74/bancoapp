package com.rubens.proy.bancoapp.domain.model;

import com.rubens.proy.bancoapp.domain.util.GeneraIds;

import java.sql.Timestamp;
import java.util.List;

public class Cliente {
    private Long id;
    private String nome;
    private String email;
    private String documento;
    private List<Cuenta> cuentas;
    public Cliente() {}
    public Cliente(Long id, String nome, String email, String documento, List<Cuenta>cuentas) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.documento = documento;
        this.cuentas = cuentas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public List<Cuenta> getCuentas() {
        return cuentas;
    }

    public void setCuentas(List<Cuenta> cuentas) {
        this.cuentas = cuentas;
    }

}
