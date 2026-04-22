package com.giovanna.br.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.giovanna.br.dto.ClienteRequestDTO;
import com.giovanna.br.dto.ClienteResponseDTO;
import com.giovanna.br.entities.Cliente;
import com.giovanna.br.repositories.ClienteRepository;

@Service
public class ClienteService {
	
	private final ClienteRepository clienterepository;
	
	 @Autowired
	 public ClienteService(ClienteRepository clienterepository) {
	        this.clienterepository = clienterepository;
	    }

	 public ClienteResponseDTO salvar(ClienteRequestDTO dto) {

	        Cliente cliente = new Cliente();
	        cliente.setNome(dto.getNome());
	        cliente.setEmail(dto.getEmail());

	        Cliente salvo = clienterepository.save(cliente);

	        return converterParaResponse(salvo);
	    }

	 public List<ClienteResponseDTO> listarTodos() {
	        return clienterepository.findAll()
	                .stream()
	                .map(this::converterParaResponse)
	                .collect(Collectors.toList());
	    }
	 public ClienteResponseDTO buscarPorId(Long id) {
	        Cliente cliente = clienterepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

	        return converterParaResponse(cliente);
	    }

	 public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto) {

	        Cliente cliente = clienterepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

	        cliente.setNome(dto.getNome());
	        cliente.setEmail(dto.getEmail());

	        Cliente atualizado = clienterepository.save(cliente);

	        return converterParaResponse(atualizado);
	    }

	 public void deletar(Long id) {

	        if (!clienterepository.existsById(id)) {
	            throw new RuntimeException("Cliente não encontrado");
	        }

	        clienterepository.deleteById(id);
	    }
	 
	 private ClienteResponseDTO converterParaResponse(Cliente cliente) {

	        ClienteResponseDTO dto = new ClienteResponseDTO();

	        dto.setId(cliente.getId());
	        dto.setNome(cliente.getNome());
	        dto.setEmail(cliente.getEmail());

	        return dto;
	    }
	}


