package com.mercadorias.gerenciador_mercadorias.service;

import com.mercadorias.gerenciador_mercadorias.dto.FornecedorCreateDTO;
import com.mercadorias.gerenciador_mercadorias.entity.Fornecedor;
import com.mercadorias.gerenciador_mercadorias.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FornecedorService {
    @Autowired
    private FornecedorRepository fornecedorRepository;

    public FornecedorCreateDTO findById(UUID id){
        Fornecedor fornecedor = fornecedorRepository.findById(id).orElseThrow();
        FornecedorCreateDTO fornecedorCreateDTO = convertToDTO(fornecedor);
        return fornecedorCreateDTO;
    }
    //metodo para salvar um fornecedor
    public FornecedorCreateDTO save(FornecedorCreateDTO fornecedorCreateDTO) {
        Fornecedor fornecedor = convertToEntity(fornecedorCreateDTO);
        fornecedor = fornecedorRepository.save(fornecedor);
        return convertToDTO(fornecedor);
    }
    //metodo para atualizar um fornecedor
    public FornecedorCreateDTO update(UUID id, FornecedorCreateDTO fornecedorCreateDTO) {
        Fornecedor fornecedor = convertToEntity(fornecedorCreateDTO);
        fornecedor.setId(id);
        fornecedor = fornecedorRepository.save(fornecedor);
        return convertToDTO(fornecedor);
    }
    //metodo para deletar um fornecedor
    public void deleteById(UUID id) {
        fornecedorRepository.deleteById(id);
    }

    //metodo para listar todos os fornecedores
    public List<FornecedorCreateDTO> findAll() {
        List<Fornecedor> fornecedores = fornecedorRepository.findAll();
        //criar lista de fornecedorCreateDTO
        List<FornecedorCreateDTO> fornecedorCreateDTOs = new ArrayList<>();
        //para cada fornecedor na lista de fornecedores, converter para DTO e add
        for (Fornecedor fornecedor : fornecedores) {
            fornecedorCreateDTOs.add(convertToDTO(fornecedor));
        }
        return fornecedorCreateDTOs;
    }

    public FornecedorCreateDTO convertToDTO(Fornecedor fornecedor) {
        FornecedorCreateDTO fornecedorCreateDTO = new FornecedorCreateDTO();
        fornecedorCreateDTO.setNome(fornecedor.getNome());
        fornecedorCreateDTO.setContato(fornecedor.getContato());
        fornecedorCreateDTO.setEndereco(fornecedor.getEndereco());
        return fornecedorCreateDTO;
    }

    public Fornecedor convertToEntity(FornecedorCreateDTO fornecedorCreateDTO) {
        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setNome(fornecedorCreateDTO.getNome());
        fornecedor.setContato(fornecedorCreateDTO.getContato());
        fornecedor.setEndereco(fornecedorCreateDTO.getEndereco());
        return fornecedor;
    }
}
