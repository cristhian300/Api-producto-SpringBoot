package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.client;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ApiResponse;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ClienteRequest;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ClienteResponse;

import java.util.List;


@Service
public class ClienteRestClient {

    private final RestClient restClient;
    private final String baseUrl = "http://localhost:8084/api/v1/clientes";

    public ClienteRestClient(RestClient restClient) {
        this.restClient = restClient;
    }

    // Método auxiliar para obtener el header Authorization de la request entrante
    private String obtenerTokenActual() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            return attributes.getRequest().getHeader(HttpHeaders.AUTHORIZATION);
        }
        return null;
    }

    public List<ClienteResponse> findAll() {
        return restClient.get()
                .uri(baseUrl)
                .header(HttpHeaders.AUTHORIZATION, obtenerTokenActual()) // 👈 Propaga el token entrante automáticamente
                .retrieve()
                .body(new ParameterizedTypeReference<List<ClienteResponse>>() {});
    }

    public ApiResponse<ClienteResponse> findById(Long id) {
        return restClient.get()
                .uri(baseUrl + "/{id}", id)
                .header(HttpHeaders.AUTHORIZATION, obtenerTokenActual())
                .retrieve()
                .body(new ParameterizedTypeReference<ApiResponse<ClienteResponse>>() {});
    }

    public ApiResponse<ClienteResponse> add(ClienteRequest request) {
        return restClient.post()
                .uri(baseUrl)
                .header(HttpHeaders.AUTHORIZATION, obtenerTokenActual())
                .body(request)
                .retrieve()
                .body(new ParameterizedTypeReference<ApiResponse<ClienteResponse>>() {});
    }
} 
