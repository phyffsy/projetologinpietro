package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Estoque;
import com.example.demo.Repository.EstoqueRepository;

@Service
public class EstoqueService {

    @Autowired
    private EstoqueRepository repository;

    public Estoque salvar(Estoque estoque) {
        return repository.save(estoque);
    }

    public List<Estoque> listar() {
        return repository.findAll();
    }

    public Estoque buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Estoque> buscarPorNome(String nome) {
        return repository.findByNomeProdutoContainingIgnoreCase(nome);
    }

    public Estoque atualizar(Long id, Estoque estoque) {

        Estoque existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        existente.setNomeProduto(estoque.getNomeProduto());
        existente.setQuantidade(estoque.getQuantidade());
        existente.setPreco(estoque.getPreco());
        existente.setDescricao(estoque.getDescricao());

        return repository.save(existente);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}