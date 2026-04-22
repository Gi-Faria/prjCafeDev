package com.giovanna.br.dto;

import java.time.LocalDate;

import com.giovanna.br.entities.Cliente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PedidoRequestDTO {
	
	@NotBlank(message = "Descrição é obrigatória")
	private String descricao;
	
	 @NotNull(message = "Valor é obrigatório")
	    @Positive(message = "Valor deve ser maior que zero")
	private double valorTotal;
	
	 @NotNull(message = "Cliente é obrigatório")
	    private Long clienteId;
	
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

		 public Long getClienteId() {
		        return clienteId;
		    }

		    public void setClienteId(Long clienteId) {
		        this.clienteId = clienteId;
		    }

	}


