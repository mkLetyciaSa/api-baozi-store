package com.baozistore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private LocalDate clienteDesde;

    // construtor vazio
    public Cliente() {
    }

    // GET ID
    public Long getId() {
        return id;
    }

    // SET ID
    public void setId(Long id) {
        this.id = id;
    }

    // GET NOME
    public String getNome() {
        return nome;
    }

    // SET NOME
    public void setNome(String nome) {
        this.nome = nome;
    }

    // GET CLIENTE DESDE
    public LocalDate getClienteDesde() {
        return clienteDesde;
    }

    // SET CLIENTE DESDE
    public void setClienteDesde(LocalDate clienteDesde) {
        this.clienteDesde = clienteDesde;
    }
}