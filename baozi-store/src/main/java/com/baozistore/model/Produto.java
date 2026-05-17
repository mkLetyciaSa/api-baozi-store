package com.baozistore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private Double preco;

    private Integer estoque;

    // construtor vazio
    public Produto() {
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

    // GET PRECO
    public Double getPreco() {
        return preco;
    }

    // SET PRECO
    public void setPreco(Double preco) {
        this.preco = preco;
    }

    // GET ESTOQUE
    public Integer getEstoque() {
        return estoque;
    }

    // SET ESTOQUE
    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}