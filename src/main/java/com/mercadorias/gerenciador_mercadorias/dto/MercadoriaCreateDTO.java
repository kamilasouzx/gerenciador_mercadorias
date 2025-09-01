package com.mercadorias.gerenciador_mercadorias.dto;

import java.text.DecimalFormat;

public class MercadoriaCreateDTO {
    private String nome;
    private DecimalFormat preco;
    private int quantidade;
    private String categoria;

    public MercadoriaCreateDTO() {
    }

    public MercadoriaCreateDTO(String nome,  DecimalFormat preco, int quantidade, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.categoria = categoria;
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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
