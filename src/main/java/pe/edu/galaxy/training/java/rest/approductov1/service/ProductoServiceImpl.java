package pe.edu.galaxy.training.java.rest.approductov1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.Producto;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.repository.ProductoRespository;

@Service
public class ProductoServiceImpl implements ProductoService{

	@Autowired
	private ProductoRespository  productoRespository;
	
	@Override
	public List<Producto> findAll() {
		return productoRespository.findAllCustom();
		//return productoRespository.findAll();
	}

	@Override
	public Producto add(Producto producto) {
		return productoRespository.save(producto);
	}

	@Override
	public Producto update(Producto producto) {
		Producto oProducto= productoRespository.getReferenceById(producto.getId());
		
		BeanUtils.copyProperties(producto, oProducto);
		
		//oProducto.setNombre(producto.getNombre());
		
		return productoRespository.save(oProducto);
	}

	@Override
	public Producto delete(Producto producto) {
		Producto oProducto= productoRespository.getReferenceById(producto.getId());
		oProducto.setEstado("0");
		return productoRespository.save(oProducto);
	}

	@Override
	public Optional<Producto> findById(Long id) {
		return productoRespository.findById(id);
	}

	@Override
	public List<Producto> findByNombreLike(String nombre) {
		return productoRespository.findByNombreLike("%"+nombre+"%");
	}

}
