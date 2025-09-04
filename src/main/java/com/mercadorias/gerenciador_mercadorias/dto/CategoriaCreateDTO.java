package com.mercadorias.gerenciador_mercadorias.dto;

import java.util.UUID;

public class CategoriaCreateDTO {
    private String nome;
    private String descricao;

    public CategoriaCreateDTO(){

    }

    public CategoriaCreateDTO(UUID id, String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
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
}


