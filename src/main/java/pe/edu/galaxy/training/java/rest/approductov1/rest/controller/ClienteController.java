package pe.edu.galaxy.training.java.rest.approductov1.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.client.ClienteRestClient;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ApiResponse;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ClienteRequest;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ClienteResponse;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos-clientes") // Ajusta la ruta base según tu caso
public class ClienteController {

    private final ClienteRestClient clienteRestClient;

    // Inyección de dependencias por constructor
    public ClienteController(ClienteRestClient clienteRestClient) {
        this.clienteRestClient = clienteRestClient;
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> findAll() {
        List<ClienteResponse> clientes = clienteRestClient.findAll();
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClienteResponse>> findById(@PathVariable Long id) {
        ApiResponse<ClienteResponse> response = clienteRestClient.findById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ClienteResponse>> add(@RequestBody ClienteRequest request) {
        ApiResponse<ClienteResponse> response = clienteRestClient.add(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}