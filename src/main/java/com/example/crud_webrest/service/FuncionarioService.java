package com.example.crud_webrest.service;

import com.example.crud_webrest.dto.FuncionarioDTO;
import com.example.crud_webrest.model.Funcionario;
import com.example.crud_webrest.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {
    
    @Autowired
    private FuncionarioRepository funcionarioRepository;
    
    public List<FuncionarioDTO> listarTodos() {
        return funcionarioRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }
    
    public Optional<FuncionarioDTO> buscarPorId(Long id) {
        return funcionarioRepository.findById(id).map(this::toDTO);
    }
    
    public FuncionarioDTO salvar(FuncionarioDTO dto) {
        if (funcionarioRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email já cadastrado: " + dto.getEmail());
        }
        
        Funcionario funcionario = funcionarioRepository.save(toEntity(dto));
        return toDTO(funcionario);
    }
    
    public FuncionarioDTO atualizar(Long id, FuncionarioDTO dto) {
        Funcionario existente = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não existe"));
        
        if (!existente.getEmail().equals(dto.getEmail()) && 
            funcionarioRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email já cadastrado");
        }
        
        existente.setNome(dto.getNome());
        existente.setCargo(dto.getCargo());
        existente.setEmail(dto.getEmail());
        existente.setSalario(dto.getSalario());
        
        return toDTO(funcionarioRepository.save(existente));
    }
    
    public void deletar(Long id) {
        if (!funcionarioRepository.existsById(id)) {
            throw new RuntimeException("Funcionário não existe");
        }
        funcionarioRepository.deleteById(id);
    }
    
    public List<FuncionarioDTO> buscarPorCargo(String cargo) {
        return funcionarioRepository.findByCargo(cargo).stream()
                .map(this::toDTO)
                .toList();
    }
    
    private FuncionarioDTO toDTO(Funcionario funcionario) {
        return new FuncionarioDTO(
                funcionario.getId(),
                funcionario.getNome(),
                funcionario.getCargo(),
                funcionario.getEmail(),
                funcionario.getSalario()
        );
    }
    
    private Funcionario toEntity(FuncionarioDTO dto) {
        return new Funcionario(
                dto.getNome(),
                dto.getCargo(),
                dto.getEmail(),
                dto.getSalario()
        );
    }
}
