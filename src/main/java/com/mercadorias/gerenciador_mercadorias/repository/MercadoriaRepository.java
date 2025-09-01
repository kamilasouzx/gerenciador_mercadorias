package com.mercadorias.gerenciador_mercadorias.repository;

import com.mercadorias.gerenciador_mercadorias.entity.Mercadoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MercadoriaRepository extends
        JpaRepository<Mercadoria, UUID> {
    //save, delete, update, findAll , findById
}
