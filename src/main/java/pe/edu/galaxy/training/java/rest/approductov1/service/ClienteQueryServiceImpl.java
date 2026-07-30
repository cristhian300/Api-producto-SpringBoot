package pe.edu.galaxy.training.java.rest.approductov1.service;

import org.springframework.stereotype.Service;
import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;
import pe.edu.galaxy.training.java.rest.approductov1.domain.ports.in.queries.ClienteQueryUseCase;
import pe.edu.galaxy.training.java.rest.approductov1.domain.ports.out.ClienteQueryRepositoryPort;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoDto;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoProjection;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteQueryServiceImpl implements ClienteQueryUseCase {

    private final ClienteQueryRepositoryPort queryRepositoryPort;

    public ClienteQueryServiceImpl(ClienteQueryRepositoryPort queryRepositoryPort) {
        this.queryRepositoryPort = queryRepositoryPort;
    }

    @Override
    public List<Cliente> findAll() {
        return queryRepositoryPort.findAll();
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return queryRepositoryPort.findById(id);
    }

    @Override
    public List<Cliente> findByRazonSocialLike(String razonSocial) {
        return queryRepositoryPort.findByRazonSocialLike(razonSocial);
    }

    @Override
    public Optional<Cliente> findByRuc(String ruc) {
        return queryRepositoryPort.findByRuc(ruc);
    }

    @Override
    public List<Cliente> findByCorreo(String correo) {
        return queryRepositoryPort.findByCorreo(correo);
    }

	@Override
	public List<ClientePedidoProjection> findClientePedidosProjection() {
		// TODO Auto-generated method stub
		return queryRepositoryPort.findClientePedidosProjection();
	}

	@Override
	public List<ClientePedidoDto> findClientePedidosRecord() {
		// TODO Auto-generated method stub
		return queryRepositoryPort.findClientePedidosRecord();
	}
}
