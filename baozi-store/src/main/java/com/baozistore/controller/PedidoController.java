package com.baozistore.controller;

import com.baozistore.model.Pedido;
import com.baozistore.repository.PedidoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    // CRIAR PEDIDO
    @PostMapping
    public Pedido criarPedido(@RequestBody Pedido pedido) {
        return repository.save(pedido);
    }

    // LISTAR TODOS
    @GetMapping
    public List<Pedido> listarPedidos() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // DELETAR
    @DeleteMapping("/{id}")
    public void deletarPedido(@PathVariable Long id) {
        repository.deleteById(id);
    }
}