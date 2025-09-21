package com.example.crud_webrest.service;

import com.example.crud_webrest.dto.ClienteDTO;
import com.example.crud_webrest.model.Cliente;
import com.example.crud_webrest.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    public List<ClienteDTO> listarTodos() {
        return clienteRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }
    
    public Optional<ClienteDTO> buscarPorId(Long id) {
        return clienteRepository.findById(id).map(this::toDTO);
    }
    
    public ClienteDTO salvar(ClienteDTO dto) {
        if (clienteRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email já cadastrado");
        }
        
        Cliente cliente = clienteRepository.save(toEntity(dto));
        return toDTO(cliente);
    }
    
    public ClienteDTO atualizar(Long id, ClienteDTO dto) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não existe"));
        
        if (!existente.getEmail().equals(dto.getEmail()) && 
            clienteRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email já cadastrado");
        }
        
        existente.setNome(dto.getNome());
        existente.setEmail(dto.getEmail());
        existente.setTelefone(dto.getTelefone());
        existente.setEndereco(dto.getEndereco());
        
        return toDTO(clienteRepository.save(existente));
    }
    
    public void deletar(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente não existe");
        }
        clienteRepository.deleteById(id);
    }
    
    public List<ClienteDTO> buscarPorNome(String nome) {
        return clienteRepository.findByNomeContainingIgnoreCase(nome).stream()
                .map(this::toDTO)
                .toList();
    }
    
    private ClienteDTO toDTO(Cliente cliente) {
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getTelefone(),
                cliente.getEndereco()
        );
    }
    
    private Cliente toEntity(ClienteDTO dto) {
        return new Cliente(
                dto.getNome(),
                dto.getEmail(),
                dto.getTelefone(),
                dto.getEndereco()
        );
    }
}
