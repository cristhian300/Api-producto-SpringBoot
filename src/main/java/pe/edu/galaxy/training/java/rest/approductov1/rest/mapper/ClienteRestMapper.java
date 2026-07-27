package pe.edu.galaxy.training.java.rest.approductov1.rest.mapper;

import org.mapstruct.Mapper;
import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ClienteRequest;
import pe.edu.galaxy.training.java.rest.approductov1.rest.dto.ClienteResponse;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClienteRestMapper {

    // Request -> Dominio
    Cliente toDomain(ClienteRequest request);

    // Dominio -> Response
    ClienteResponse toResponse(Cliente domain);

    // Mapeo de listas para los GET
    List<ClienteResponse> toResponseList(List<Cliente> domainList);
}
