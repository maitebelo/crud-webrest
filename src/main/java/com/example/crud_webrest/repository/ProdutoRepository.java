package com.example.crud_webrest.repository;

import com.example.crud_webrest.model.Produto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends MongoRepository<Produto, String> {
    List<Produto> findByCategoria(String categoria);
    List<Produto> findByNomeContainingIgnoreCase(String nome);
    List<Produto> findByEstoqueGreaterThan(Integer estoque);
    List<Produto> findByPrecoBetween(Double precoMin, Double precoMax);
}
