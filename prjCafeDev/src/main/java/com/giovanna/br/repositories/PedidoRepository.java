package com.giovanna.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.giovanna.br.entities.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}
