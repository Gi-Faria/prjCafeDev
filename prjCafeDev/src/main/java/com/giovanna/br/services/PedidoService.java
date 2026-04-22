package com.giovanna.br.services;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.giovanna.br.dto.PedidoRequestDTO;
import com.giovanna.br.dto.PedidoResponseDTO;
import com.giovanna.br.entities.Cliente;
import com.giovanna.br.entities.Pedido;
import com.giovanna.br.repositories.ClienteRepository;
import com.giovanna.br.repositories.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    @Autowired
    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    public PedidoResponseDTO salvar(PedidoRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValorTotal());
        pedido.setCliente(cliente);

        Pedido salvo = pedidoRepository.save(pedido);

        return converterParaResponse(salvo);
    }

    public List<PedidoResponseDTO> listarTodos() {
        return pedidoRepository.findAll()
                .stream()
                .map(this::converterParaResponse)
                .collect(Collectors.toList());
    }

    public PedidoResponseDTO buscarPorId(Long id) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        return converterParaResponse(pedido);
    }

    public PedidoResponseDTO atualizar(Long id, PedidoRequestDTO dto) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValorTotal());
        pedido.setCliente(cliente);

        Pedido atualizado = pedidoRepository.save(pedido);

        return converterParaResponse(atualizado);
    }

    public void deletar(Long id) {

        if (!pedidoRepository.existsById(id)) {
            throw new RuntimeException("Pedido não encontrado");
        }

        pedidoRepository.deleteById(id);
    }

    private PedidoResponseDTO converterParaResponse(Pedido pedido) {

        PedidoResponseDTO dto = new PedidoResponseDTO();

        dto.setId(pedido.getId());
        dto.setDescricao(pedido.getDescricao());
        dto.setValorTotal(pedido.getValorTotal());

        if (pedido.getCliente() != null) {
            dto.setNomeCliente(pedido.getCliente().getNome());
            dto.setClienteId(pedido.getCliente().getId());
        }

        return dto;
    }
}