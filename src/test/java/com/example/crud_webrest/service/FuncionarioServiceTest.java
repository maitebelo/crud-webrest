package com.example.crud_webrest.service;

import com.example.crud_webrest.dto.FuncionarioDTO;
import com.example.crud_webrest.model.Funcionario;
import com.example.crud_webrest.repository.FuncionarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FuncionarioServiceTest {
    
    @Mock
    private FuncionarioRepository funcionarioRepository;
    
    @InjectMocks
    private FuncionarioService funcionarioService;
    
    private Funcionario funcionarioTeste;
    private FuncionarioDTO funcionarioDTOTeste;
    
    @BeforeEach
    void setUp() {
        funcionarioTeste = new Funcionario();
        funcionarioTeste.setId(1L);
        funcionarioTeste.setNome("João Silva");
        funcionarioTeste.setCargo("Desenvolvedor");
        funcionarioTeste.setEmail("joao@empresa.com");
        funcionarioTeste.setSalario(5000.0);
        
        funcionarioDTOTeste = new FuncionarioDTO();
        funcionarioDTOTeste.setNome("João Silva");
        funcionarioDTOTeste.setCargo("Desenvolvedor");
        funcionarioDTOTeste.setEmail("joao@empresa.com");
        funcionarioDTOTeste.setSalario(5000.0);
    }
    
    @Test
    void testListarTodos() {
        when(funcionarioRepository.findAll()).thenReturn(Arrays.asList(funcionarioTeste));
        
        List<FuncionarioDTO> resultado = funcionarioService.listarTodos();
        
        assertEquals(1, resultado.size());
        assertEquals("João Silva", resultado.get(0).getNome());
        verify(funcionarioRepository).findAll();
    }
    
    @Test
    void testBuscarPorId() {
        when(funcionarioRepository.findById(1L)).thenReturn(Optional.of(funcionarioTeste));
        
        Optional<FuncionarioDTO> resultado = funcionarioService.buscarPorId(1L);
        
        assertTrue(resultado.isPresent());
        assertEquals("João Silva", resultado.get().getNome());
        verify(funcionarioRepository).findById(1L);
    }
    
    @Test
    void testSalvarFuncionario() {
        when(funcionarioRepository.existsByEmail("joao@empresa.com")).thenReturn(false);
        when(funcionarioRepository.save(any(Funcionario.class))).thenReturn(funcionarioTeste);
        
        FuncionarioDTO resultado = funcionarioService.salvar(funcionarioDTOTeste);
        
        assertEquals("João Silva", resultado.getNome());
        verify(funcionarioRepository).existsByEmail("joao@empresa.com");
        verify(funcionarioRepository).save(any(Funcionario.class));
    }
    
    @Test
    void testSalvarFuncionarioComEmailDuplicado() {
        when(funcionarioRepository.existsByEmail("joao@empresa.com")).thenReturn(true);
        
        assertThrows(RuntimeException.class, () -> {
            funcionarioService.salvar(funcionarioDTOTeste);
        });
        
        verify(funcionarioRepository).existsByEmail("joao@empresa.com");
        verify(funcionarioRepository, never()).save(any(Funcionario.class));
    }
    
    @Test
    void testAtualizarFuncionario() {
        when(funcionarioRepository.findById(1L)).thenReturn(Optional.of(funcionarioTeste));
        when(funcionarioRepository.existsByEmail("joao@empresa.com")).thenReturn(false);
        when(funcionarioRepository.save(any(Funcionario.class))).thenReturn(funcionarioTeste);
        
        FuncionarioDTO resultado = funcionarioService.atualizar(1L, funcionarioDTOTeste);
        
        assertEquals("João Silva", resultado.getNome());
        verify(funcionarioRepository).findById(1L);
        verify(funcionarioRepository).save(any(Funcionario.class));
    }
    
    @Test
    void testDeletarFuncionario() {
        when(funcionarioRepository.existsById(1L)).thenReturn(true);
        
        funcionarioService.deletar(1L);
        
        verify(funcionarioRepository).existsById(1L);
        verify(funcionarioRepository).deleteById(1L);
    }
}
