package com.example.crud_webrest.repository;

import com.example.crud_webrest.model.Projeto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProjetoRepository extends MongoRepository<Projeto, String> {
    List<Projeto> findByStatus(String status);
    List<Projeto> findByResponsavel(String responsavel);
    List<Projeto> findByNomeContainingIgnoreCase(String nome);
    List<Projeto> findByStatusAndDataInicioAfter(String status, LocalDate dataInicio);
}
