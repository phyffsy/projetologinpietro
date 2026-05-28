package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Produtos;
import com.example.demo.Repository.ProdutosRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutosService {

    private final ProdutosRepository repository;

    public List<Produtos> listarTodos() {
        return repository.findAll();
    }

    public Optional<Produtos> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Produtos salvar(Produtos produtos) {
        return repository.save(produtos);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}