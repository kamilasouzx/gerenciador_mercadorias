package com.mercadorias.gerenciador_mercadorias.repository;

import com.mercadorias.gerenciador_mercadorias.entity.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FornecedorRepository extends JpaRepository<Fornecedor, UUID> {
    //repository.save(fornecedor);
}
