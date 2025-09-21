package com.example.crud_webrest.service;

import com.example.crud_webrest.dto.FornecedorDTO;
import com.example.crud_webrest.exception.FornecedorNaoEncontradoException;
import com.example.crud_webrest.model.Fornecedor;
import com.example.crud_webrest.repository.FornecedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedorService {
    
    private final FornecedorRepository fornecedorRepository;
    
    public FornecedorService(FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }
    
    public List<FornecedorDTO> listarTodos() {
        return fornecedorRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }
    
    public Optional<FornecedorDTO> buscarPorId(String id) {
        return fornecedorRepository.findById(id)
                .map(this::toDTO);
    }
    
    public FornecedorDTO salvar(FornecedorDTO dto) {
        Fornecedor fornecedor = toEntity(dto);
        fornecedor = fornecedorRepository.save(fornecedor);
        return toDTO(fornecedor);
    }
    
    public FornecedorDTO atualizar(String id, FornecedorDTO dto) {
        Fornecedor fornecedor = fornecedorRepository.findById(id)
                .orElseThrow(() -> new FornecedorNaoEncontradoException("Fornecedor não encontrado"));
        
        fornecedor.setNome(dto.getNome());
        fornecedor.setEmail(dto.getEmail());
        fornecedor.setTelefone(dto.getTelefone());
        fornecedor.setCnpj(dto.getCnpj());
        fornecedor.setEndereco(dto.getEndereco());
        fornecedor.setCategoria(dto.getCategoria());
        
        fornecedor = fornecedorRepository.save(fornecedor);
        return toDTO(fornecedor);
    }
    
    public void deletar(String id) {
        if (!fornecedorRepository.existsById(id)) {
            throw new FornecedorNaoEncontradoException("Fornecedor não encontrado");
        }
        fornecedorRepository.deleteById(id);
    }
    
    private FornecedorDTO toDTO(Fornecedor fornecedor) {
        return new FornecedorDTO(
                fornecedor.getId(),
                fornecedor.getNome(),
                fornecedor.getEmail(),
                fornecedor.getTelefone(),
                fornecedor.getCnpj(),
                fornecedor.getEndereco(),
                fornecedor.getCategoria()
        );
    }
    
    private Fornecedor toEntity(FornecedorDTO dto) {
        Fornecedor fornecedor = new Fornecedor(
                dto.getNome(),
                dto.getEmail(),
                dto.getTelefone(),
                dto.getCnpj(),
                dto.getEndereco(),
                dto.getCategoria()
        );
        fornecedor.setId(dto.getId());
        return fornecedor;
    }
}
