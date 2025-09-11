package com.mercadorias.gerenciador_mercadorias.dto;

import com.mercadorias.gerenciador_mercadorias.entity.Categoria;
import com.mercadorias.gerenciador_mercadorias.entity.Fornecedor;

import java.math.BigDecimal;

public class MercadoriaCreateDTO {
    private String nome;
    private BigDecimal preco;
    private int quantidade;
    private Categoria categoria;
    private Fornecedor fornecedor;

    public MercadoriaCreateDTO () {

    }

    public MercadoriaCreateDTO(String nome, BigDecimal preco, int quantidade, Categoria categoria, Fornecedor fornecedor) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoria = categoria;
        this.fornecedor = fornecedor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }
}