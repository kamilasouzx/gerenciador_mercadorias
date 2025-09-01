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
        //retorna uma entidade mercadoria
        Mercadoria mercadoria = mercadoriaRepository.findById(id).orElseThrow();
        //metodo para converter uma mercadoria entity em mercadoriaCreateDTO
        MercadoriaCreateDTO mercadoriaCreateDTO = convertToDTO(mercadoria);
        return mercadoriaCreateDTO;
    }

    //metodo para salvar uma mercadoria
    public MercadoriaCreateDTO save(MercadoriaCreateDTO mercadoriaCreateDTO) {
        Mercadoria mercadoria = convertToEntity(mercadoriaCreateDTO);
        mercadoria = mercadoriaRepository.save(mercadoria);
        return convertToDTO(mercadoria);
    }

    //metodo para atualizar uma mercadoria
    public MercadoriaCreateDTO update(UUID id, MercadoriaCreateDTO mercadoriaCreateDTO) {
        Mercadoria mercadoria = convertToEntity(mercadoriaCreateDTO);
        mercadoria.setId(id);
        mercadoria = mercadoriaRepository.save(mercadoria);
        return convertToDTO(mercadoria);
    }

    //metodo para deletar uma mercadoria
    public void deleteById(UUID id) {
        mercadoriaRepository.deleteById(id);
    }

    //metodo para listar todas as mercadorias
    public List<MercadoriaCreateDTO> findAll() {
        List<Mercadoria> mercadorias = mercadoriaRepository.findAll();
        //criar lista de mercadoriaCreateDTO
        List<MercadoriaCreateDTO> mercadoriaCreateDTOs = new ArrayList<>();
        //para cada mercadoria na lista de mercadorias, converter para DTO e add
        for (Mercadoria mercadoria : mercadorias) {
            mercadoriaCreateDTOs.add(convertToDTO(mercadoria));
        }
        return mercadoriaCreateDTOs;
    }

    public MercadoriaCreateDTO convertToDTO(Mercadoria mercadoria) {
        MercadoriaCreateDTO mercadoriaCreateDTO = new MercadoriaCreateDTO();
        mercadoriaCreateDTO.setNome(mercadoria.getNome());
        mercadoriaCreateDTO.setPreco(mercadoria.getPreco());
        mercadoriaCreateDTO.setQuantidade(mercadoria.getQuantidade());
        return mercadoriaCreateDTO;
    }

    public Mercadoria convertToEntity(MercadoriaCreateDTO mercadoriaCreateDTO) {
        Mercadoria mercadoria = new Mercadoria();
        mercadoria.setNome(mercadoriaCreateDTO.getNome());
        mercadoria.setPreco(mercadoriaCreateDTO.getPreco());
        mercadoria.setQuantidade(mercadoriaCreateDTO.getQuantidade());
        return mercadoria;
    }
}
