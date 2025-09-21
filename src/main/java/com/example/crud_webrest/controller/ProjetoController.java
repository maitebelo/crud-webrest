package com.example.crud_webrest.controller;

import com.example.crud_webrest.dto.ProjetoDTO;
import com.example.crud_webrest.service.ProjetoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/projetos")
public class ProjetoController {
    
    private final ProjetoService projetoService;
    
    public ProjetoController(ProjetoService projetoService) {
        this.projetoService = projetoService;
    }
    
    @GetMapping
    public List<ProjetoDTO> listar() {
        return projetoService.listarTodos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ProjetoDTO> buscar(@PathVariable String id) {
        Optional<ProjetoDTO> projeto = projetoService.buscarPorId(id);
        return projeto.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<ProjetoDTO> criar(@Valid @RequestBody ProjetoDTO dto) {
        ProjetoDTO projeto = projetoService.salvar(dto);
        return ResponseEntity.created(URI.create("/api/projetos/" + projeto.getId()))
                .body(projeto);
    }
    
    @PutMapping("/{id}")
    public ProjetoDTO atualizar(@PathVariable String id, @Valid @RequestBody ProjetoDTO dto) {
        return projetoService.atualizar(id, dto);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        projetoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/status/{status}")
    public List<ProjetoDTO> porStatus(@PathVariable String status) {
        return projetoService.buscarPorStatus(status);
    }
    
    @GetMapping("/responsavel/{responsavel}")
    public List<ProjetoDTO> porResponsavel(@PathVariable String responsavel) {
        return projetoService.buscarPorResponsavel(responsavel);
    }
    
    @GetMapping("/nome/{nome}")
    public List<ProjetoDTO> porNome(@PathVariable String nome) {
        return projetoService.buscarPorNome(nome);
    }
}
