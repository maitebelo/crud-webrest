package com.example.crud_webrest.controller;

import com.example.crud_webrest.dto.ProdutoDTO;
import com.example.crud_webrest.model.Produto;
import com.example.crud_webrest.repository.ProdutoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
public class ProdutoControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @Autowired
    private ProdutoRepository produtoRepository;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    private Produto produtoTeste;
    
    @BeforeEach
    void setUp() {
        produtoRepository.deleteAll();
        
        produtoTeste = new Produto();
        produtoTeste.setNome("Notebook Dell");
        produtoTeste.setDescricao("Notebook para desenvolvimento");
        produtoTeste.setPreco(2500.0);
        produtoTeste.setEstoque(10);
        produtoTeste.setCategoria("Informática");
        produtoTeste.setDataCriacao(LocalDateTime.now());
        produtoTeste.setDataAtualizacao(LocalDateTime.now());
        produtoTeste = produtoRepository.save(produtoTeste);
    }
    
    @Test
    void testListarTodos() throws Exception {
        mockMvc.perform(get("/api/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].nome").value("Notebook Dell"))
                .andExpect(jsonPath("$[0].categoria").value("Informática"));
    }
    
    @Test
    void testBuscarPorId() throws Exception {
        mockMvc.perform(get("/api/produtos/" + produtoTeste.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Notebook Dell"))
                .andExpect(jsonPath("$.preco").value(2500.0));
    }
    
    @Test
    void testCriarProduto() throws Exception {
        ProdutoDTO novoProduto = new ProdutoDTO();
        novoProduto.setNome("Mouse Logitech");
        novoProduto.setDescricao("Mouse sem fio");
        novoProduto.setPreco(150.0);
        novoProduto.setEstoque(50);
        novoProduto.setCategoria("Acessórios");
        
        mockMvc.perform(post("/api/produtos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(novoProduto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Mouse Logitech"))
                .andExpect(jsonPath("$.preco").value(150.0));
    }
    
    @Test
    void testBuscarPorCategoria() throws Exception {
        mockMvc.perform(get("/api/produtos/categoria/Informática"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].categoria").value("Informática"));
    }
}
