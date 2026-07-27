package pe.edu.galaxy.training.java.rest.approductov1.rest;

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

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.ClienteEntity;
import pe.edu.galaxy.training.java.rest.approductov1.rest.request.ClienteRequest;
import pe.edu.galaxy.training.java.rest.approductov1.service.ClienteService;

@RestController
@RequestMapping("/clientes/v1")
public class ClienteController {
	
	@Autowired
	private ClienteService clienteService;

	@GetMapping
	public List<ClienteEntity> findAll(){
		return this.clienteService.findAll();
	}
	
	@GetMapping("by-razonSocial")
	public List<ClienteEntity> findByRazonSocialLike(@RequestParam String razonSocial){
		return this.clienteService.findByRazonSocialLike(razonSocial);
	}
	
	@PostMapping("by-razonSocial-post")
	public List<ClienteEntity> findByRazonSocialLikePost( @RequestBody ClienteRequest clienteRequest){
		return this.clienteService.findByRazonSocialLike(clienteRequest.getRazonSocial());
	}
	
	@GetMapping("/{id}")
	public Optional<ClienteEntity> findById(@PathVariable Long id){ 
		return this.clienteService.findById(id);
	}
	
	@GetMapping("/ruc/{ruc}")
	public Optional<ClienteEntity> findByRuc(@PathVariable String ruc){ 
		return this.clienteService.findByRuc(ruc);
	}
	
	@PostMapping
	public ClienteEntity add(@RequestBody ClienteEntity cliente){
		return this.clienteService.add(cliente);
	}
	
	@PutMapping("/{id}")
	public ClienteEntity update(@PathVariable Long id, @RequestBody ClienteEntity cliente){
		cliente.setId(id);
		return this.clienteService.update(cliente);
	}
	
	@DeleteMapping("/{id}")
	public ClienteEntity delete(@PathVariable Long id){
		return this.clienteService.delete(ClienteEntity.builder().id(id).build());
	}
	
	@GetMapping("/correo/{correo}")
	public List<ClienteEntity> findByCorreo(@PathVariable String correo){
		return this.clienteService.findByCorreo(correo);
	}
	
}
