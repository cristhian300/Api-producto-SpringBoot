package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto;

public record ClientePedidoDto(
	    Long idCliente,
	    String razonSocial,
	    String ruc,
	    Long idPedido,
	    Double totalPedido,
	    String estadoPedido
	) {}