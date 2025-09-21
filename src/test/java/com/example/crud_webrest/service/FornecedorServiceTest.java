package com.example.crud_webrest.service;

import com.example.crud_webrest.dto.FornecedorDTO;
import com.example.crud_webrest.model.Fornecedor;
import com.example.crud_webrest.repository.FornecedorRepository;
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

/**
 * Testes unitários para FornecedorService
 * Testa a lógica de negócio do Redis
 */
@ExtendWith(MockitoExtension.class)
public class FornecedorServiceTest {
    
    @Mock
    private FornecedorRepository fornecedorRepository;
    
    @InjectMocks
    private FornecedorService fornecedorService;
    
    private Fornecedor fornecedorTeste;
    private FornecedorDTO fornecedorDTOTeste;
    
    @BeforeEach
    void setUp() {
        fornecedorTeste = new Fornecedor();
        fornecedorTeste.setId("123");
        fornecedorTeste.setNome("Fornecedor ABC");
        fornecedorTeste.setEmail("contato@abc.com");
        fornecedorTeste.setTelefone("(11) 99999-9999");
        fornecedorTeste.setCnpj("12.345.678/0001-90");
        fornecedorTeste.setEndereco("Rua das Flores, 123");
        fornecedorTeste.setCategoria("Tecnologia");
        
        fornecedorDTOTeste = new FornecedorDTO();
        fornecedorDTOTeste.setNome("Fornecedor ABC");
        fornecedorDTOTeste.setEmail("contato@abc.com");
        fornecedorDTOTeste.setTelefone("(11) 99999-9999");
        fornecedorDTOTeste.setCnpj("12.345.678/0001-90");
        fornecedorDTOTeste.setEndereco("Rua das Flores, 123");
        fornecedorDTOTeste.setCategoria("Tecnologia");
    }
    
    @Test
    void testListarTodos() {
        // Arrange
        List<Fornecedor> fornecedores = Arrays.asList(fornecedorTeste);
        when(fornecedorRepository.findAll()).thenReturn(fornecedores);
        
        // Act
        List<FornecedorDTO> resultado = fornecedorService.listarTodos();
        
        // Assert
        assertEquals(1, resultado.size());
        assertEquals("Fornecedor ABC", resultado.get(0).getNome());
        verify(fornecedorRepository).findAll();
    }
    
    @Test
    void testBuscarPorId() {
        // Arrange
        when(fornecedorRepository.findById("123")).thenReturn(Optional.of(fornecedorTeste));
        
        // Act
        Optional<FornecedorDTO> resultado = fornecedorService.buscarPorId("123");
        
        // Assert
        assertTrue(resultado.isPresent());
        assertEquals("Fornecedor ABC", resultado.get().getNome());
        verify(fornecedorRepository).findById("123");
    }
    
    @Test
    void testSalvarFornecedor() {
        // Arrange
        when(fornecedorRepository.save(any(Fornecedor.class))).thenReturn(fornecedorTeste);
        
        // Act
        FornecedorDTO resultado = fornecedorService.salvar(fornecedorDTOTeste);
        
        // Assert
        assertEquals("Fornecedor ABC", resultado.getNome());
        verify(fornecedorRepository).save(any(Fornecedor.class));
    }
    
    @Test
    void testAtualizarFornecedor() {
        // Arrange
        when(fornecedorRepository.findById("123")).thenReturn(Optional.of(fornecedorTeste));
        when(fornecedorRepository.save(any(Fornecedor.class))).thenReturn(fornecedorTeste);
        
        // Act
        FornecedorDTO resultado = fornecedorService.atualizar("123", fornecedorDTOTeste);
        
        // Assert
        assertEquals("Fornecedor ABC", resultado.getNome());
        verify(fornecedorRepository).findById("123");
        verify(fornecedorRepository).save(any(Fornecedor.class));
    }
    
    @Test
    void testDeletarFornecedor() {
        // Arrange
        when(fornecedorRepository.existsById("123")).thenReturn(true);
        
        // Act
        fornecedorService.deletar("123");
        
        // Assert
        verify(fornecedorRepository).existsById("123");
        verify(fornecedorRepository).deleteById("123");
    }
}
