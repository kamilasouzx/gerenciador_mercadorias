package com.mercadorias.gerenciador_mercadorias.repository;

import com.mercadorias.gerenciador_mercadorias.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoriaRepository extends
        JpaRepository<Categoria, UUID> {
}
