package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Produtos;
import com.example.demo.Service.ProdutosService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutosController {

    private final ProdutosService produtosService;

    @GetMapping
    public List<Produtos> listar() {
        return produtosService.listarTodos();
    }

    @GetMapping("/{id}")
    public Produtos buscar(@PathVariable Long id) {
        return produtosService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    @PostMapping
    public Produtos salvar(@RequestBody Produtos produtos) {
        return produtosService.salvar(produtos);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        produtosService.deletar(id);
    }
}