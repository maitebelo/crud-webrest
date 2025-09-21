package com.example.crud_webrest.controller;

import com.example.crud_webrest.dto.FuncionarioDTO;
import com.example.crud_webrest.service.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/funcionarios")
public class FuncionarioController {
    
    private final FuncionarioService funcionarioService;
    
    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }
    
    @GetMapping
    public List<FuncionarioDTO> listar() {
        return funcionarioService.listarTodos();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioDTO> buscar(@PathVariable Long id) {
        Optional<FuncionarioDTO> funcionario = funcionarioService.buscarPorId(id);
        return funcionario.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<FuncionarioDTO> criar(@Valid @RequestBody FuncionarioDTO dto) {
        FuncionarioDTO funcionario = funcionarioService.salvar(dto);
        return ResponseEntity.created(URI.create("/api/funcionarios/" + funcionario.getId()))
                .body(funcionario);
    }
    
    @PutMapping("/{id}")
    public FuncionarioDTO atualizar(@PathVariable Long id, @Valid @RequestBody FuncionarioDTO dto) {
        return funcionarioService.atualizar(id, dto);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        funcionarioService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/cargo/{cargo}")
    public List<FuncionarioDTO> porCargo(@PathVariable String cargo) {
        return funcionarioService.buscarPorCargo(cargo);
    }
}
