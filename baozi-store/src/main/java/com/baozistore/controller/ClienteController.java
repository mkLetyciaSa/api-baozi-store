package com.baozistore.controller;

import com.baozistore.model.Cliente;
import com.baozistore.repository.ClienteRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    // CRIAR CLIENTE
    @PostMapping
    public Cliente criarCliente(@RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    // LISTAR TODOS
    @GetMapping
    public List<Cliente> listarClientes() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Cliente buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // DELETAR
    @DeleteMapping("/{id}")
    public void deletarCliente(@PathVariable Long id) {
        repository.deleteById(id);
    }
}