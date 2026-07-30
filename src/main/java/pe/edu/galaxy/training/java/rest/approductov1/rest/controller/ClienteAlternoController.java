package pe.edu.galaxy.training.java.rest.approductov1.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;
import pe.edu.galaxy.training.java.rest.approductov1.domain.ports.in.commands.ClienteCommandUseCase;
import pe.edu.galaxy.training.java.rest.approductov1.domain.ports.in.queries.ClienteQueryUseCase;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.ClientePersistenceAdapter;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoDto;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoProjection;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ApiResponse;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ClienteRequest;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ClienteResponse;
import pe.edu.galaxy.training.java.rest.approductov1.rest.mapper.ClienteRestMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.extern.slf4j.Slf4j;

@Slf4j // 👈 2. Anotación mágica de Lombok
@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteAlternoController {

	 

	private final ClienteQueryUseCase queryUseCase;
	private final ClienteCommandUseCase commandUseCase;
	private final ClienteRestMapper restMapper;

	// Inyección por constructor limpia sin @Autowired explícito
	public ClienteAlternoController(ClienteQueryUseCase queryUseCase,
			ClienteCommandUseCase commandUseCase,
			ClienteRestMapper restMapper ) {
		
		this.queryUseCase = queryUseCase;
		this.commandUseCase = commandUseCase;
		this.restMapper = restMapper;
		 
	}

	@GetMapping
	public ResponseEntity<List<ClienteResponse>> findAll() {
		List<Cliente> clientes = queryUseCase.findAll();

		return ResponseEntity.ok(restMapper.toResponseList(clientes));
	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<ClienteResponse>> findById(@PathVariable Long id) {

		return queryUseCase.findById(id)
				.map(cliente -> ResponseEntity.ok(ApiResponse.success(restMapper.toResponse(cliente), "todo ok")))

				.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(ApiResponse.<ClienteResponse>error("404", "Cliente no encontrado con id: " + id)));
	}

	@PostMapping
	public ResponseEntity<ApiResponse<ClienteResponse>> add(@RequestBody ClienteRequest request) {
		Cliente clienteDomain = restMapper.toDomain(request);
		Cliente clienteGuardado = commandUseCase.add(clienteDomain);
		return ResponseEntity.status(HttpStatus.CREATED).body(
				ApiResponse.success("201", restMapper.toResponse(clienteGuardado), "Cliente creado correctamente"));
	}

	/**
	 * @param id
	 * @param request
	 * @return
	 */
	@PutMapping("/{id}")
	public ResponseEntity<ApiResponse<ClienteResponse>> actualizar(@PathVariable long id,
			@RequestBody ClienteRequest request) {

 
						
		Cliente clienteGuardado = commandUseCase.updateAlterno(id, restMapper.toDomain(request)	);

		return ResponseEntity.ok(ApiResponse.success(restMapper.toResponse(clienteGuardado), "cliente actualizado")

		);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
		commandUseCase.delete(id);
//		return ResponseEntity.noContent().build();
		return  ResponseEntity.ok(ApiResponse.success( null, "Registro eliminado " + id));
	}
	
	// ==========================================================
		// NUEVOS ENDPOINTS CONSULTAS JOIN (PROJECTION Y RECORD)
		// ==========================================================

		@GetMapping("/pedidos/projection")
		public ResponseEntity<ApiResponse<List<ClientePedidoProjection>>> findClientePedidosProjection() {
			List<ClientePedidoProjection> lista = queryUseCase.findClientePedidosProjection();
			return ResponseEntity.ok(ApiResponse.success(lista, "Consulta JOIN realizada con éxito (Interface Projection)"));
		}

		@GetMapping("/pedidos/record")
		public ResponseEntity<ApiResponse<List<ClientePedidoDto>>> findClientePedidosRecord() {
			List<ClientePedidoDto> lista = queryUseCase.findClientePedidosRecord();
			return ResponseEntity.ok(ApiResponse.success(lista, "Consulta JOIN realizada con éxito (Java 17 Record DTO)"));
		}

	@PostMapping("/testEnvio")
	public ResponseEntity<String> getMethodName(@RequestBody ClienteRequest dato) {

		String direccion = dato.getDireccion();
		log.info("===> Registros encontrados: {}", direccion); // Log tipo DEBUG

		dato.setDireccion("pamplona city");

		var nuevaDireccion = dato.getDireccion();

		log.info("===> direccion editata: {}", nuevaDireccion); // Log tipo DEBUG

		var entity = new ClienteRequest();
		entity.setCorreo("cris@gmail.com");
		entity.setDireccion("cosito");

		var listMultiple = new ArrayList<ClienteRequest>();
		listMultiple.add(dato);

		listMultiple.add(entity);

		log.info("===>Total registrado {} | Listado creado: {}", listMultiple.size(), listMultiple); // Log tipo DEBUG

		listMultiple.forEach(x -> {
			if ("123456".equals(x.getRazonSocial())) {
				x.setEstado("0");
			}

		});

		log.info("===>Editado Total registrado {} | Listado creado: {}", listMultiple.size(), listMultiple);

		var filtroLista = listMultiple.stream().filter(x -> x.getRazonSocial() == null).toList();
		log.info("===>Total registrado {} |  filtroLista: {}", filtroLista.size(), filtroLista); // Log tipo DEBUG

		var listado = queryUseCase.findAll();

		var primeraEntidad = listado.stream().findFirst();

		var correos = listado.stream().filter(p -> p.getId() != null).map(Cliente::getCorreo)
				.collect(Collectors.joining(", "));

		log.info("===> Registros encontrados: {}", correos); // Log tipo DEBUG
		log.info("===> Registros encontrados: {}", primeraEntidad); // Log tipo DEBUG
 
		return ResponseEntity.ok("mi valor " + listado);
	}

}
