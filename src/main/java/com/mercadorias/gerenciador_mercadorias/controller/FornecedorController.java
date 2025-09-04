package com.mercadorias.gerenciador_mercadorias.controller;

import com.mercadorias.gerenciador_mercadorias.dto.FornecedorCreateDTO;
import com.mercadorias.gerenciador_mercadorias.service.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/fornecedor")
public class FornecedorController {
        @Autowired
        FornecedorService service;

        // pegar um fornecedor pelo seu id
        @GetMapping("/{id}")
        public FornecedorCreateDTO findById(@PathVariable("id") UUID id){
            return service.findById (id);
        }
        // pegar todos os fornecedores
        @GetMapping
        public List<FornecedorCreateDTO> findAll(){
            return service.findAll();
        }
        // salvar um fornecedor
        @PostMapping
        public FornecedorCreateDTO save(
                @RequestBody FornecedorCreateDTO fornecedorCreateDTO ){
            return service.save(fornecedorCreateDTO);
        }
        // atualizar um fornecedor
        @PutMapping("/{id}")
        public FornecedorCreateDTO update(
                @PathVariable("id")UUID id,
                @RequestBody FornecedorCreateDTO fornecedorCreateDTO){
            return service.update(id,fornecedorCreateDTO);
        }
        // deletar um fornecedor pelo seu id
        @DeleteMapping("/{id}")
        public void deleteById(@PathVariable("id")UUID id){
            service.deleteById(id);
        }
    }

