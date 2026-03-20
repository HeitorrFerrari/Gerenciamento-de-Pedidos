package com.mh.GerenciamentoDePedidos.repositories;

import com.mh.GerenciamentoDePedidos.models.PedidoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoRepository extends JpaRepository<PedidoModel, Long> {

}
