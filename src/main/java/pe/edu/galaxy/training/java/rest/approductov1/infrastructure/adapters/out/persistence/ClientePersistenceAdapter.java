package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;

import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;
import pe.edu.galaxy.training.java.rest.approductov1.domain.ports.out.ClienteCommandRepositoryPort;
import pe.edu.galaxy.training.java.rest.approductov1.domain.ports.out.ClienteQueryRepositoryPort;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoDto;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoProjection;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.ClienteEntity;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.QClienteEntity;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.QPedidoEntity;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.mapper.ClientePersistenceMapper;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.repository.ClienteRepository;

 
@Component
public class ClientePersistenceAdapter implements ClienteQueryRepositoryPort, ClienteCommandRepositoryPort {

    private final ClienteRepository clienteRepository;
    private final ClientePersistenceMapper clienteMapper;
    
   
    private final JPAQueryFactory queryFactory;

   
	public ClientePersistenceAdapter(ClienteRepository clienteRepository, ClientePersistenceMapper clienteMapper,JPAQueryFactory queryFactory) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
        this.queryFactory = queryFactory;
    }

    // --- MÉTODOS DE LECTURA (ClienteQueryRepositoryPort) ---

    @Override
    public List<Cliente> findAll() {
        List<ClienteEntity> entities = clienteRepository.findAll();
        return clienteMapper.toDomainList(entities);
    }

    @Override
    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id)
        		.filter( x-> "1".equals( x.getEstado())   )
                .map(clienteMapper::toDomain)
//                .filter(Objects::nonNull)
                ;
                
    }

    @Override
    public List<Cliente> findByRazonSocialLike(String razonSocial) {
        List<ClienteEntity> entities = clienteRepository.findByRazonSocialContaining(razonSocial);
        return clienteMapper.toDomainList(entities);
    }

    @Override
    public Optional<Cliente> findByRuc(String ruc) {
        return clienteRepository.findByRuc(ruc)
                .map(clienteMapper::toDomain);
    }

    @Override
    public List<Cliente> findByCorreo(String correo) {
        List<ClienteEntity> entities = clienteRepository.findByCorreo(correo);
        return clienteMapper.toDomainList(entities);
    }

    // --- MÉTODOS DE ESCRITURA (ClienteCommandRepositoryPort) ---

    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity entity = clienteMapper.toEntity(cliente);
        ClienteEntity savedEntity = clienteRepository.save(entity);
        return clienteMapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
    	
    	var item = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
    	
    	item.setEstado("0");
    	clienteRepository.save(item);
//        clienteRepository.deleteById(id);
    }

	@Override
	public List<ClientePedidoProjection> findClientePedidosProjection() {
		// TODO Auto-generated method stub
		return clienteRepository.findClientePedidosProjection();
	}

	@Override
	public List<ClientePedidoDto> findClientePedidosRecord() {
		// TODO Auto-generated method stub
		return clienteRepository.findClientePedidosRecord();
	}
	
	public List<ClientePedidoDto> obtenerClientesPedidosQueryDSL() {
	    QClienteEntity cliente = QClienteEntity.clienteEntity;
	    QPedidoEntity pedido = QPedidoEntity.pedidoEntity;

	    return queryFactory
	        .select(Projections.constructor(
	            ClientePedidoDto.class,
	            cliente.id,
	            cliente.razonSocial,
	            cliente.ruc,
	            pedido.id,
	            pedido.total,
	            pedido.estado
	        ))
	        .from(cliente)
	        .innerJoin(cliente.pedidos, pedido)
	        .where(cliente.estado.eq("1"))
	        .fetch();
	}
}
