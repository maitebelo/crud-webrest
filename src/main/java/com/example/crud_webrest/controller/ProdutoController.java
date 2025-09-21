package com.example.crud_webrest.controller;

import com.example.crud_webrest.dto.ProdutoDTO;
import com.example.crud_webrest.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    
    private final ProdutoService produtoService;
    
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }
    
    @GetMapping
    public List<ProdutoDTO> listar() {
        return produtoService.listarTodos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoDTO> buscar(@PathVariable String id) {
        Optional<ProdutoDTO> produto = produtoService.buscarPorId(id);
        return produto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<ProdutoDTO> criar(@Valid @RequestBody ProdutoDTO dto) {
        ProdutoDTO produto = produtoService.salvar(dto);
        return ResponseEntity.created(URI.create("/api/produtos/" + produto.getId()))
                .body(produto);
    }
    
    @PutMapping("/{id}")
    public ProdutoDTO atualizar(@PathVariable String id, @Valid @RequestBody ProdutoDTO dto) {
        return produtoService.atualizar(id, dto);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        produtoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/categoria/{categoria}")
    public List<ProdutoDTO> porCategoria(@PathVariable String categoria) {
        return produtoService.buscarPorCategoria(categoria);
    }
    
    @GetMapping("/nome/{nome}")
    public List<ProdutoDTO> porNome(@PathVariable String nome) {
        return produtoService.buscarPorNome(nome);
    }
    
    @GetMapping("/estoque-baixo/{limite}")
    public List<ProdutoDTO> estoqueBaixo(@PathVariable Integer limite) {
        return produtoService.buscarComEstoqueBaixo(limite);
    }
}
