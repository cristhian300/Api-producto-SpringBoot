package pe.edu.galaxy.training.java.rest.approductov1.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.ClienteEntity;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.repository.ClienteRepository;

@Service
public class ClienteServiceImpl implements ClienteService{

	@Autowired
	private ClienteRepository  clienteRespository;
	
	@Override
	public List<ClienteEntity> findAll() {
		return clienteRespository.findAllCustom();
	}

	@Override
	public ClienteEntity add(ClienteEntity cliente) {
		return clienteRespository.save(cliente);
	}

	@Override
	public ClienteEntity update(ClienteEntity cliente) {
		ClienteEntity oCliente= clienteRespository.getById(cliente.getId());
		
		BeanUtils.copyProperties(cliente, oCliente);
		
		return clienteRespository.save(oCliente);
	}

	@Override
	public ClienteEntity delete(ClienteEntity cliente) {
		ClienteEntity oCliente= clienteRespository.getById(cliente.getId());
		oCliente.setEstado("0");
		return clienteRespository.save(oCliente);
	}

	@Override
	public Optional<ClienteEntity> findById(Long id) {
		return clienteRespository.findById(id);
	}

	@Override
	public List<ClienteEntity> findByRazonSocialLike(String razonSocial) {
		return clienteRespository.findByRazonSocialLike("%"+razonSocial+"%");
	}

	@Override
	public Optional<ClienteEntity> findByRuc(String ruc) {
		return clienteRespository.findByRuc(ruc);
	}

	@Override
	public List<ClienteEntity> findByCorreo(String correo) {
		// TODO Auto-generated method stub
		return clienteRespository.findByCorreo(correo);
	}

}
