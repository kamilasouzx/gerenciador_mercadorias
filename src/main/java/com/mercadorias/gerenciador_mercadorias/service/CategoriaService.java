package com.mercadorias.gerenciador_mercadorias.service;

import com.mercadorias.gerenciador_mercadorias.dto.CategoriaCreateDTO;
import com.mercadorias.gerenciador_mercadorias.entity.Categoria;
import com.mercadorias.gerenciador_mercadorias.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CategoriaService {
    @Autowired
    private CategoriaRepository categoriaRepository;

    public CategoriaCreateDTO findById(UUID id) {
        //retorna uma entidade categoria
        Categoria categoria = categoriaRepository.findById(id).orElseThrow();
        //metodo para converter uma categoria entity em categoriaCreateDTO
        CategoriaCreateDTO categoriaCreateDTO = convertToDTO(categoria);
        return categoriaCreateDTO;
    }

    //metodo para salvar uma categoria
    public CategoriaCreateDTO save(CategoriaCreateDTO categoriaCreateDTO) {
        Categoria categoria = convertToEntity(categoriaCreateDTO);
        categoria = categoriaRepository.save(categoria);
        return convertToDTO(categoria);
    }
    //metodo para atualizar uma categoria
    public CategoriaCreateDTO update(UUID id, CategoriaCreateDTO categoriaCreateDTO) {
        Categoria categoria = convertToEntity(categoriaCreateDTO);
        categoria.setId(id);
        categoria = categoriaRepository.save(categoria);
        return convertToDTO(categoria);
    }

    //metodo para deletar uma categoria
    public void deleteById(UUID id) {
        categoriaRepository.deleteById(id);
    }

    //metodo para listar todas as categorias
    public List<CategoriaCreateDTO> findAll() {
        List<Categoria> categorias = categoriaRepository.findAll();
        //criar lista de categoriaCreateDTO
        List<CategoriaCreateDTO> categoriaCreateDTOs = new ArrayList<>();
        //para cada categoria na lista de categorias, converter para DTO e add
        for (Categoria categoria : categorias) {
            categoriaCreateDTOs.add(convertToDTO(categoria));
        }
        return categoriaCreateDTOs;
    }

    public CategoriaCreateDTO convertToDTO(Categoria categoria) {
        CategoriaCreateDTO categoriaCreateDTO = new CategoriaCreateDTO();
        categoriaCreateDTO.setNome(categoria.getNome());
        categoriaCreateDTO.setDescricao(categoria.getDescricao());
        return categoriaCreateDTO;
    }

    public Categoria convertToEntity(CategoriaCreateDTO categoriaCreateDTO) {
        Categoria categoria = new Categoria();
        categoria.setNome(categoriaCreateDTO.getNome());
        categoria.setDescricao(categoriaCreateDTO.getDescricao());
        return categoria;
    }
}
