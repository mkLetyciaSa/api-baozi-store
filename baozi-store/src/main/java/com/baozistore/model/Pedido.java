package com.baozistore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clienteId;

    private Long produtoId;

    private Integer quantidade;

    // construtor vazio
    public Pedido() {
    }

    // GET ID
    public Long getId() {
        return id;
    }

    // SET ID
    public void setId(Long id) {
        this.id = id;
    }

    // GET CLIENTE ID
    public Long getClienteId() {
        return clienteId;
    }

    // SET CLIENTE ID
    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    // GET PRODUTO ID
    public Long getProdutoId() {
        return produtoId;
    }

    // SET PRODUTO ID
    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    // GET QUANTIDADE
    public Integer getQuantidade() {
        return quantidade;
    }

    // SET QUANTIDADE
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}