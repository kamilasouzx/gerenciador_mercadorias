package com.mercadorias.gerenciador_mercadorias.entity;


import jakarta.persistence.OneToOne;

public class Address {

    @OneToOne(mappedBy = "address")
    private Warehouse warehouse;
}
