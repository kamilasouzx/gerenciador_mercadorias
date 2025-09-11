package com.mercadorias.gerenciador_mercadorias.service;

import com.mercadorias.gerenciador_mercadorias.dto.MercadoriaCreateDTO;
import com.mercadorias.gerenciador_mercadorias.entity.Mercadoria;
import com.mercadorias.gerenciador_mercadorias.repository.MercadoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MercadoriaService {
    @Autowired
    private MercadoriaRepository mercadoriaRepository;

    public MercadoriaCreateDTO findById(UUID id) {
//        retorna uma entidade Mercadoria
        Mercadoria mercadoria = mercadoriaRepository.findById(id).orElseThrow();
//        metodo para converter uma mercadoria entity em mercadoriaCreateDto
        MercadoriaCreateDTO mercadoriaCreateDTO = convertToDto(mercadoria);
        return mercadoriaCreateDTO;
    }

    //    metodo para salvar uma mercadoria
    public MercadoriaCreateDTO save(MercadoriaCreateDTO mercadoriaDto) {
        Mercadoria mercadoria = convertToEntity(mercadoriaDto);
        mercadoria = mercadoriaRepository.save(mercadoria);
        return convertToDto(mercadoria);
    }

    //    metodo para atualizar uma mercadoria
    public MercadoriaCreateDTO update(UUID id, MercadoriaCreateDTO mercadoriaDto) {
        Mercadoria mercadoria = convertToEntity (mercadoriaDto);
        mercadoria.setId(id);
        mercadoria = mercadoriaRepository.save(mercadoria);
        return convertToDto(mercadoria);
    }

    //    metodo para deletar uma mercadoria
    public void deleteById(UUID id) {
        mercadoriaRepository.deleteById(id);
    }

    //    metodo para listar todas as mercadorias
    public List<MercadoriaCreateDTO> findAll() {
        List<Mercadoria> mercadorias = mercadoriaRepository.findAll();
//        criar lista de mercadoriaCreateDTO
        List<MercadoriaCreateDTO> mercadoriasDTO = new ArrayList<>();
//        para cada mercadoria na lista de mercadoria, converter para Dto e add na lista dto
        for (Mercadoria mercadoria : mercadorias) {
            mercadoriasDTO.add(convertToDto(mercadoria));
        }
        return mercadoriasDTO;
    }

    public MercadoriaCreateDTO convertToDto(Mercadoria mercadoria) {
        MercadoriaCreateDTO mercadoriaCreateDTO = new MercadoriaCreateDTO();
//        pegar os dados da mercadoria e passar para o mercadoriaCreateDto
        mercadoriaCreateDTO.setNome(mercadoria.getNome());
        mercadoriaCreateDTO.setPreco(mercadoria.getPreco());
        mercadoriaCreateDTO.setQuantidade(mercadoria.getQuantidade());
        mercadoriaCreateDTO.setCategoria(mercadoria.getCategoria());
        mercadoriaCreateDTO.setFornecedor(mercadoria.getFornecedor());
        return mercadoriaCreateDTO;
    }

    public Mercadoria convertToEntity(MercadoriaCreateDTO mercadoriaCreateDTO) {
        Mercadoria mercadoria = new Mercadoria();
        mercadoria.setNome((mercadoriaCreateDTO.getNome()));
        mercadoria.setPreco(mercadoriaCreateDTO.getPreco());
        mercadoria.setQuantidade(mercadoriaCreateDTO.getQuantidade());
        mercadoria.setCategoria(mercadoriaCreateDTO.getCategoria());
        mercadoria.setFornecedor(mercadoriaCreateDTO.getFornecedor());
        return mercadoria;
    }
}