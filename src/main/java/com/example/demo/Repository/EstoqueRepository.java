package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

    List<Estoque> findByNomeProdutoContainingIgnoreCase(String nome);

}