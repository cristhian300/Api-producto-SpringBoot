package pe.edu.galaxy.training.java.rest.approductov1.domain.ports.out;

import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;

public interface ClienteCommandRepositoryPort {
	Cliente save(Cliente cliente);
    void deleteById(Long id);
}
