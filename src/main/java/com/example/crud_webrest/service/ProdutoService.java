package com.example.crud_webrest.service;

import com.example.crud_webrest.dto.ProdutoDTO;
import com.example.crud_webrest.model.Produto;
import com.example.crud_webrest.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    
    @Autowired
    private ProdutoRepository produtoRepository;
    
    public List<ProdutoDTO> listarTodos() {
        return produtoRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }
    
    public Optional<ProdutoDTO> buscarPorId(String id) {
        return produtoRepository.findById(id)
                .map(this::toDTO);
    }
    
    public ProdutoDTO salvar(ProdutoDTO dto) {
        Produto produto = toEntity(dto);
        produto.setDataCriacao(LocalDateTime.now());
        produto.setDataAtualizacao(LocalDateTime.now());
        
        produto = produtoRepository.save(produto);
        return toDTO(produto);
    }
    
    public ProdutoDTO atualizar(String id, ProdutoDTO dto) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não existe"));
        
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPreco(dto.getPreco());
        produto.setEstoque(dto.getEstoque());
        produto.setCategoria(dto.getCategoria());
        produto.setTags(dto.getTags());
        produto.setDataAtualizacao(LocalDateTime.now());
        
        produto = produtoRepository.save(produto);
        return toDTO(produto);
    }
    
    public void deletar(String id) {
        if (!produtoRepository.existsById(id)) {
            throw new RuntimeException("Produto não existe");
        }
        produtoRepository.deleteById(id);
    }
    
    public List<ProdutoDTO> buscarPorCategoria(String categoria) {
        return produtoRepository.findByCategoria(categoria).stream()
                .map(this::toDTO)
                .toList();
    }
    
    public List<ProdutoDTO> buscarPorNome(String nome) {
        return produtoRepository.findByNomeContainingIgnoreCase(nome).stream()
                .map(this::toDTO)
                .toList();
    }
    
    public List<ProdutoDTO> buscarComEstoqueBaixo(Integer limite) {
        return produtoRepository.findByEstoqueGreaterThan(limite).stream()
                .map(this::toDTO)
                .toList();
    }
    
    private ProdutoDTO toDTO(Produto produto) {
        ProdutoDTO dto = new ProdutoDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getEstoque(),
                produto.getCategoria()
        );
        dto.setTags(produto.getTags());
        dto.setDataCriacao(produto.getDataCriacao());
        dto.setDataAtualizacao(produto.getDataAtualizacao());
        return dto;
    }
    
    private Produto toEntity(ProdutoDTO dto) {
        Produto produto = new Produto(
                dto.getNome(),
                dto.getDescricao(),
                dto.getPreco(),
                dto.getEstoque(),
                dto.getCategoria()
        );
        produto.setId(dto.getId());
        produto.setTags(dto.getTags());
        return produto;
    }
}
