package pe.edu.galaxy.training.java.rest.approductov1.domain.ports.in.queries;

import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteQueryUseCase {
	List<Cliente> findAll();
    Optional<Cliente> findById(Long id);
    List<Cliente> findByRazonSocialLike(String razonSocial);
    Optional<Cliente> findByRuc(String ruc);
    List<Cliente> findByCorreo(String correo);
}
