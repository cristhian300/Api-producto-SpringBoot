package pe.edu.galaxy.training.java.rest.approductov1.domain.ports.in.queries;

import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoDto;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoProjection;

import java.util.List;
import java.util.Optional;

public interface ClienteQueryUseCase {
	List<Cliente> findAll();
    Optional<Cliente> findById(Long id);
    List<Cliente> findByRazonSocialLike(String razonSocial);
    Optional<Cliente> findByRuc(String ruc);
    List<Cliente> findByCorreo(String correo);
    
    List<ClientePedidoProjection> findClientePedidosProjection();
    List<ClientePedidoDto> findClientePedidosRecord();
}
