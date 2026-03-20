package com.mh.GerenciamentoDePedidos.controllers;


import com.mh.GerenciamentoDePedidos.models.PedidoModel;
import com.mh.GerenciamentoDePedidos.services.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping (path = "/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<PedidoModel> criarPedido(@RequestBody PedidoModel pedidoModel){
        PedidoModel request = pedidoService.criarPedido(pedidoModel);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(pedidoModel.getId())
                .toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<PedidoModel>> buscarTodosPedidos(){
        List<PedidoModel> request = pedidoService.buscarTodosPedidos();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public PedidoModel buscarId(@PathVariable Long id) {
        return pedidoService.buscarId(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?>deletarPedido (@PathVariable Long id){
        pedidoService.deletarPedido(id);
        return ResponseEntity.noContent().build();
    }
}
