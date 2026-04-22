package com.giovanna.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.giovanna.br.entities.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
