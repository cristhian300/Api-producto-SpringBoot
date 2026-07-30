package pe.edu.galaxy.training.java.rest.approductov1.rest.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.Producto;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ProductoRequest;
import pe.edu.galaxy.training.java.rest.approductov1.service.ProductoService;

@RestController
@RequestMapping("/productos/v1")
public class ProductoController {
	
	@Autowired
	private ProductoService productoService;

	@GetMapping /*	Predeterminado 	*/
	public List<Producto> findAll(){
		return this.productoService.findAll();
	}
	
	
	@GetMapping("by-nombre")
	public List<Producto> findByNombreLike(@RequestParam String nombre){
		return this.productoService.findByNombreLike(nombre);
	}
	
	@PostMapping("by-nombre-post")
	public List<Producto> findByNombreLike( @RequestBody ProductoRequest productoRequest){
		return this.productoService.findByNombreLike(productoRequest.getNombre());
	}
	
	@GetMapping("/{id}")
	public Optional<Producto> findById(@PathVariable Long id){ /* User frendly- URL amigable*/
		return this.productoService.findById(id);
	}
	
	@PostMapping
	public Producto add(@RequestBody Producto producto){
		return this.productoService.add(producto);
	}
	
	@PutMapping("/{id}")
	public Producto update(@PathVariable Long id, @RequestBody Producto producto){
		producto.setId(id);
		return this.productoService.update(producto);
	}
	
	@DeleteMapping("/{id}")
	public Producto delete(@PathVariable Long id){
		Producto prmProducto= new Producto();
		prmProducto.setId(id);
		return this.productoService.delete(/*prmProducto*/Producto.builder().id(id).build());
	}
	
}
