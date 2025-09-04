package com.mercadorias.gerenciador_mercadorias.entity;

import jakarta.persistence.*;

import java.text.DecimalFormat;
import java.util.UUID;

@Entity
@Table(name = "mercadoria")
public class Mercadoria {
    @Id
    @GeneratedValue(strategy =  GenerationType.AUTO,generator="UUID")
    @Column(nullable = false,updatable = false)
    private UUID id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private DecimalFormat preco;
    @Column(nullable = false)
    private int quantidade;

    //relacionamentos
    @ManyToOne
    @JoinColumn (name = "categoria_id")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn (name = "fornecedor_id")
    private Fornecedor fornecedor;

    //construtores
    public Mercadoria() {
    }

    public Mercadoria(UUID id, String nome, DecimalFormat preco, int quantidade) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public DecimalFormat getPreco() {
        return preco;
    }

    public void setPreco(DecimalFormat preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
