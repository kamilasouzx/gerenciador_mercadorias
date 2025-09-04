package com.mercadorias.gerenciador_mercadorias.controller;

import com.mercadorias.gerenciador_mercadorias.dto.CategoriaCreateDTO;
import com.mercadorias.gerenciador_mercadorias.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/categoria")
public class CategoriaController {
    @Autowired
    CategoriaService service;

    // pegar uma categoria pelo seu id
    @ GetMapping("/{id}")
    public CategoriaCreateDTO findById(@PathVariable("id") UUID id){
        return service.findById (id);
    }
    // pegar todas as categorias
    @GetMapping
    public List<CategoriaCreateDTO> findAll(){
        return service.findAll();
    }
    // salvar uma categoria
    @PostMapping
    public CategoriaCreateDTO save(
            @RequestBody CategoriaCreateDTO categoriaCreateDTO ){
        return service.save(categoriaCreateDTO);
    }
    // atualizar uma categoria
    @PutMapping("/{id}")
    public CategoriaCreateDTO update(
            @PathVariable("id")UUID id,
            @RequestBody CategoriaCreateDTO categoriaCreateDTO){
        return service.update(id,categoriaCreateDTO);
    }
    // deletar uma categoria pelo seu id
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id")UUID id){
        service.deleteById(id);
    }
}
