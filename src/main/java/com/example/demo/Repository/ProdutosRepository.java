package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Produtos;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {
}