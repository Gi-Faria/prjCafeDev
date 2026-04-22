package com.giovanna.br.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.giovanna.br.dto.PedidoRequestDTO;
import com.giovanna.br.dto.PedidoResponseDTO;
import com.giovanna.br.entities.Pedido;
import com.giovanna.br.services.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
	
	@Autowired
	private PedidoService pedidoservice;
	
	@PostMapping
	public ResponseEntity<PedidoResponseDTO> criar(@RequestBody PedidoRequestDTO dto) {
		PedidoResponseDTO criado = pedidoservice.salvar(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(criado);
	}
	
	@GetMapping
	public ResponseEntity<List<PedidoResponseDTO>> listarTodos(){
		return ResponseEntity.ok(pedidoservice.listarTodos());
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<PedidoResponseDTO> atualizar(
	        @PathVariable Long id,
	        @RequestBody PedidoRequestDTO dto) {

	    return ResponseEntity.ok(pedidoservice.atualizar(id, dto));
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pedidoservice.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
