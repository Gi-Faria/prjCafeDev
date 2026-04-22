package com.giovanna.br.dto;

import java.time.LocalDate;

import com.giovanna.br.entities.Cliente;

public class PedidoResponseDTO {
	
	 private Long id;
	    private String descricao;
	    private double valorTotal;
	    private LocalDate dataPedido;
	    private Long clienteId;
	    private String nomeCliente;

	    public PedidoResponseDTO() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getDescricao() {
	        return descricao;
	    }

	    public void setDescricao(String descricao) {
	        this.descricao = descricao;
	    }

	    public double getValorTotal() {
	        return valorTotal;
	    }

	    public void setValorTotal(double valorTotal) {
	        this.valorTotal = valorTotal;
	    }

	    public LocalDate getDataPedido() {
	        return dataPedido;
	    }

	    public void setDataPedido(LocalDate dataPedido) {
	        this.dataPedido = dataPedido;
	    }

	    public Long getClienteId() {
	        return clienteId;
	    }

	    public void setClienteId(Long clienteId) {
	        this.clienteId = clienteId;
	    }

	    public String getNomeCliente() {
	        return nomeCliente;
	    }

	    public void setNomeCliente(String nomeCliente) {
	        this.nomeCliente = nomeCliente;
	    }
	}