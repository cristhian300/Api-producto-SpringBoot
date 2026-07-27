package pe.edu.galaxy.training.java.rest.approductov1.domain.ports.in.commands;

import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;

public interface ClienteCommandUseCase {
	Cliente add(Cliente cliente);
    Cliente update(Cliente cliente);
    
    Cliente updateAlterno(long id ,Cliente cliente);
    void delete(Long id);
}
