package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.mapper;

import org.mapstruct.Mapper;
import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.ClienteEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ClientePersistenceMapper {

    // Convierte Entity (JPA/Base de Datos) -> Objeto de Dominio
    Cliente toDomain(ClienteEntity entity);

    // Convierte Objeto de Dominio -> Entity (JPA/Base de Datos)
    ClienteEntity toEntity(Cliente domain);

    // Mapeo automático de listas
    List<Cliente> toDomainList(List<ClienteEntity> entityList);

    List<ClienteEntity> toEntityList(List<Cliente> domainList);
}
