package com.example.crud_webrest.controller;

import com.example.crud_webrest.dto.FornecedorDTO;
import com.example.crud_webrest.service.FornecedorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/fornecedores")
public class FornecedorController {
    
    private final FornecedorService fornecedorService;
    
    public FornecedorController(FornecedorService fornecedorService) {
        this.fornecedorService = fornecedorService;
    }
    
    @GetMapping
    public List<FornecedorDTO> listar() {
        return fornecedorService.listarTodos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<FornecedorDTO> buscar(@PathVariable String id) {
        Optional<FornecedorDTO> fornecedor = fornecedorService.buscarPorId(id);
        return fornecedor.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<FornecedorDTO> criar(@Valid @RequestBody FornecedorDTO dto) {
        FornecedorDTO fornecedor = fornecedorService.salvar(dto);
        return ResponseEntity.created(URI.create("/api/fornecedores/" + fornecedor.getId()))
                .body(fornecedor);
    }
    
    @PutMapping("/{id}")
    public FornecedorDTO atualizar(@PathVariable String id, @Valid @RequestBody FornecedorDTO dto) {
        return fornecedorService.atualizar(id, dto);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        fornecedorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
