package com.mercadorias.gerenciador_mercadorias.controller;

import com.mercadorias.gerenciador_mercadorias.dto.MercadoriaCreateDTO;
import com.mercadorias.gerenciador_mercadorias.service.MercadoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/mercadoria")
public class MercadoriaController {
    @Autowired
    MercadoriaService service;

    // pegar uma mercadoria pelo seu id
    @GetMapping("/{id}")
    public MercadoriaCreateDTO findById(@PathVariable("id") UUID id){
        return service.findById(id);
    }
    // pegar todas as mercadoria
    @GetMapping
    public List<MercadoriaCreateDTO> findAll(){
        return service.findAll();
    }
    // salvar uma mercadoria
    @PostMapping
    public MercadoriaCreateDTO save(
            @RequestBody MercadoriaCreateDTO mercadoriaCreateDTO ){
        return service.save(mercadoriaCreateDTO);
    }
    // atualizar uma mercadoria
    @PutMapping("/{id}")
    public MercadoriaCreateDTO update(
            @PathVariable("id")UUID id,
            @RequestBody MercadoriaCreateDTO mercadoriaCreateDTO){
        return service.update(id,mercadoriaCreateDTO);
    }
    // deletar uma mercadoria pelo seu id
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable("id")UUID id){
        service.deleteById(id);
    }
}
