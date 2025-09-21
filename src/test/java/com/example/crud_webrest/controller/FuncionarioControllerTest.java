package com.example.crud_webrest.controller;

import com.example.crud_webrest.dto.FuncionarioDTO;
import com.example.crud_webrest.model.Funcionario;
import com.example.crud_webrest.repository.FuncionarioRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
public class FuncionarioControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private FuncionarioRepository funcionarioRepository;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    private Funcionario funcionarioTeste;
    
    @BeforeEach
    void setUp() {
        funcionarioRepository.deleteAll();
        
        funcionarioTeste = new Funcionario();
        funcionarioTeste.setNome("João Silva");
        funcionarioTeste.setCargo("Desenvolvedor");
        funcionarioTeste.setEmail("joao@empresa.com");
        funcionarioTeste.setSalario(5000.0);
        funcionarioTeste = funcionarioRepository.save(funcionarioTeste);
    }
    
    @Test
    void testListarTodos() throws Exception {
        mockMvc.perform(get("/api/funcionarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].nome").value("João Silva"));
    }
    
    @Test
    void testBuscarPorId() throws Exception {
        mockMvc.perform(get("/api/funcionarios/" + funcionarioTeste.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("João Silva"));
    }
    
    @Test
    void testBuscarPorIdNaoEncontrado() throws Exception {
        mockMvc.perform(get("/api/funcionarios/999"))
                .andExpect(status().isNotFound());
    }
    
    @Test
    void testCriarFuncionario() throws Exception {
        FuncionarioDTO novo = new FuncionarioDTO();
        novo.setNome("Maria Santos");
        novo.setCargo("Analista");
        novo.setEmail("maria@empresa.com");
        novo.setSalario(4000.0);
        
        mockMvc.perform(post("/api/funcionarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(novo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Maria Santos"));
    }
    
    @Test
    void testCriarFuncionarioComEmailDuplicado() throws Exception {
        FuncionarioDTO duplicado = new FuncionarioDTO();
        duplicado.setNome("Pedro Costa");
        duplicado.setCargo("Gerente");
        duplicado.setEmail("joao@empresa.com");
        duplicado.setSalario(6000.0);
        
        mockMvc.perform(post("/api/funcionarios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(duplicado)))
                .andExpect(status().isBadRequest());
    }
    
    @Test
    void testAtualizarFuncionario() throws Exception {
        FuncionarioDTO atualizado = new FuncionarioDTO();
        atualizado.setNome("João Silva Atualizado");
        atualizado.setCargo("Desenvolvedor Senior");
        atualizado.setEmail("joao@empresa.com");
        atualizado.setSalario(6000.0);
        
        mockMvc.perform(put("/api/funcionarios/" + funcionarioTeste.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(atualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("João Silva Atualizado"));
    }
    
    @Test
    void testDeletarFuncionario() throws Exception {
        mockMvc.perform(delete("/api/funcionarios/" + funcionarioTeste.getId()))
                .andExpect(status().isNoContent());
        
        mockMvc.perform(get("/api/funcionarios/" + funcionarioTeste.getId()))
                .andExpect(status().isNotFound());
    }
    
    @Test
    void testBuscarPorCargo() throws Exception {
        mockMvc.perform(get("/api/funcionarios/cargo/Desenvolvedor"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].cargo").value("Desenvolvedor"));
    }
}
