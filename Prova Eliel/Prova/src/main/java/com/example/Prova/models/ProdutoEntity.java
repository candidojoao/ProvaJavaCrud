package com.example.Prova.models;

import jakarta.persistence.*;

@Entity(name = "product")
@Table(name = "tb_product")
public class ProdutoEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome")
    private String nome;

    @Column(name = "descricao")
    private String descricao;

    @Column(name = "preco")
    private Double preco;

    @Column(name = "status")
    @Enumerated
    private com.example.Prova.models.StatusProduto status;

    public ProdutoEntity() {}

    public ProdutoEntity(Long id, String nome, String descricao, Double preco,  com.example.Prova.models.StatusProduto status) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.status = status;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public com.example.Prova.models.StatusProduto getStatus() {
        return status;
    }

    public void setStatus(com.example.Prova.models.StatusProduto status) {
        this.status = status;
    }
}