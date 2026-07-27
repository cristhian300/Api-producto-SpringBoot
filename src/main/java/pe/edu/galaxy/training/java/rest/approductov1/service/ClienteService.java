package pe.edu.galaxy.training.java.rest.approductov1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.query.Param;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.ClienteEntity;


public interface ClienteService {
	
	List<ClienteEntity> findAll();
	
	Optional<ClienteEntity> findById(Long id);
	
	List<ClienteEntity> findByRazonSocialLike(String razonSocial);
	
	Optional<ClienteEntity> findByRuc(String ruc);

	ClienteEntity add(ClienteEntity cliente);
	
	ClienteEntity update(ClienteEntity cliente);
	
	ClienteEntity delete(ClienteEntity cliente);
	
	List<ClienteEntity> findByCorreo( String correo);
}
