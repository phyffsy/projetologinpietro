package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entity.Estoque;
import com.example.demo.Service.EstoqueService;

@RestController
@RequestMapping("/estoque")
@CrossOrigin("*")
public class EstoqueController {

    @Autowired
    private EstoqueService service;

    @PostMapping
    public Estoque salvar(@RequestBody Estoque estoque) {
        return service.salvar(estoque);
    }

    @GetMapping
    public List<Estoque> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Estoque buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/buscar")
    public List<Estoque> buscarPorNome(@RequestParam String nome) {
        return service.buscarPorNome(nome);
    }

    @PutMapping("/{id}")
    public Estoque atualizar(@PathVariable Long id,
                             @RequestBody Estoque estoque) {

        return service.atualizar(id, estoque);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}