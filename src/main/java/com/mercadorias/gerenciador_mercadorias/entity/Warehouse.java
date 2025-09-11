package com.mercadorias.gerenciador_mercadorias.entity;


import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

public class Warehouse {

    @OneToOne
    @JoinColumn (name = "address_id")
    private Address adress;
}
