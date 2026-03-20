package com.mh.GerenciamentoDePedidos.services;

import com.mh.GerenciamentoDePedidos.models.PedidoModel;
import com.mh.GerenciamentoDePedidos.repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository pedidoRepository;

    public PedidoModel criarPedido(PedidoModel pedidoModel){
        return pedidoRepository.save(pedidoModel);
    }

    public List<PedidoModel>buscarTodosPedidos(){
        return pedidoRepository.findAll();

    }
    public PedidoModel buscarId (Long id){
        return pedidoRepository.findById(id).get();
    }
    public void deletarPedido (Long id){
        pedidoRepository.deleteById(id);
    }
}
