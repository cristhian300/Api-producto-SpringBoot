package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto;

public interface ClientePedidoProjection {
    Long getIdCliente();
    String getRazonSocial();
    String getRuc();
    Long getIdPedido();
    Double getTotalPedido();
    String getEstadoPedido();
}
