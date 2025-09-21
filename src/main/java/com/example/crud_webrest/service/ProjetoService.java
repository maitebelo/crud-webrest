package com.example.crud_webrest.service;

import com.example.crud_webrest.dto.ProjetoDTO;
import com.example.crud_webrest.model.Projeto;
import com.example.crud_webrest.repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {
    
    @Autowired
    private ProjetoRepository projetoRepository;
    
    public List<ProjetoDTO> listarTodos() {
        return projetoRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }
    
    public Optional<ProjetoDTO> buscarPorId(String id) {
        return projetoRepository.findById(id)
                .map(this::toDTO);
    }
    
    public ProjetoDTO salvar(ProjetoDTO dto) {
        Projeto projeto = toEntity(dto);
        projeto.setDataCriacao(LocalDateTime.now());
        projeto.setDataAtualizacao(LocalDateTime.now());
        
        projeto = projetoRepository.save(projeto);
        return toDTO(projeto);
    }
    
    public ProjetoDTO atualizar(String id, ProjetoDTO dto) {
        Projeto projeto = projetoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projeto não existe"));
        
        projeto.setNome(dto.getNome());
        projeto.setDescricao(dto.getDescricao());
        projeto.setDataInicio(dto.getDataInicio());
        projeto.setDataFim(dto.getDataFim());
        projeto.setStatus(dto.getStatus());
        projeto.setResponsavel(dto.getResponsavel());
        projeto.setTecnologias(dto.getTecnologias());
        projeto.setDataAtualizacao(LocalDateTime.now());
        
        projeto = projetoRepository.save(projeto);
        return toDTO(projeto);
    }
    
    public void deletar(String id) {
        if (!projetoRepository.existsById(id)) {
            throw new RuntimeException("Projeto não existe");
        }
        projetoRepository.deleteById(id);
    }
    
    public List<ProjetoDTO> buscarPorStatus(String status) {
        return projetoRepository.findByStatus(status).stream()
                .map(this::toDTO)
                .toList();
    }
    
    public List<ProjetoDTO> buscarPorResponsavel(String responsavel) {
        return projetoRepository.findByResponsavel(responsavel).stream()
                .map(this::toDTO)
                .toList();
    }
    
    public List<ProjetoDTO> buscarPorNome(String nome) {
        return projetoRepository.findByNomeContainingIgnoreCase(nome).stream()
                .map(this::toDTO)
                .toList();
    }
    
    private ProjetoDTO toDTO(Projeto projeto) {
        ProjetoDTO dto = new ProjetoDTO(
                projeto.getId(),
                projeto.getNome(),
                projeto.getDescricao(),
                projeto.getDataInicio(),
                projeto.getResponsavel()
        );
        dto.setDataFim(projeto.getDataFim());
        dto.setStatus(projeto.getStatus());
        dto.setTecnologias(projeto.getTecnologias());
        dto.setDataCriacao(projeto.getDataCriacao());
        dto.setDataAtualizacao(projeto.getDataAtualizacao());
        return dto;
    }
    
    private Projeto toEntity(ProjetoDTO dto) {
        Projeto projeto = new Projeto(
                dto.getNome(),
                dto.getDescricao(),
                dto.getDataInicio(),
                dto.getResponsavel()
        );
        projeto.setId(dto.getId());
        projeto.setDataFim(dto.getDataFim());
        projeto.setStatus(dto.getStatus());
        projeto.setTecnologias(dto.getTecnologias());
        return projeto;
    }
}
