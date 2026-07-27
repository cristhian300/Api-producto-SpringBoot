package pe.edu.galaxy.training.java.rest.approductov1.service;

import java.util.List;
import java.util.Optional;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.Producto;

public interface ProductoService {
	
	List<Producto> findAll();
	
	Optional<Producto> findById(Long id);
	
	List<Producto> findByNombreLike(String nombre);

	Producto add(Producto producto);
	
	Producto update(Producto producto);
	
	Producto delete(Producto producto);
}
