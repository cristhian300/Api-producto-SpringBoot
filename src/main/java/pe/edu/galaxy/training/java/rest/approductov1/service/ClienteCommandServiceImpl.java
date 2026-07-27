package pe.edu.galaxy.training.java.rest.approductov1.service;

import org.springframework.stereotype.Service;
import pe.edu.galaxy.training.java.rest.approductov1.domain.model.Cliente;
import pe.edu.galaxy.training.java.rest.approductov1.domain.ports.in.commands.ClienteCommandUseCase;
import pe.edu.galaxy.training.java.rest.approductov1.domain.ports.out.ClienteCommandRepositoryPort;
import pe.edu.galaxy.training.java.rest.approductov1.domain.ports.out.ClienteQueryRepositoryPort;

@Service
public class ClienteCommandServiceImpl implements ClienteCommandUseCase {

    private final ClienteCommandRepositoryPort commandRepositoryPort;
    private final ClienteQueryRepositoryPort queryRepositoryPort;
    
    public ClienteCommandServiceImpl(ClienteCommandRepositoryPort commandRepositoryPort,
    		ClienteQueryRepositoryPort queryRepositoryPort) {
        this.commandRepositoryPort = commandRepositoryPort;
		this.queryRepositoryPort = queryRepositoryPort;
    }

    @Override
    public Cliente add(Cliente cliente) {
        // Aquí podrías agregar reglas de negocio/validaciones antes de guardar
        return commandRepositoryPort.save(cliente);
    }

    @Override
    public Cliente update(Cliente cliente) {
        // Validaciones o lógica de actualización
        return commandRepositoryPort.save(cliente);
    }

    @Override
    public void delete(Long id) {
        commandRepositoryPort.deleteById(id);
    }

	@Override
	public Cliente updateAlterno(long id, Cliente cliente) {

 	    var item = queryRepositoryPort.findById(id)
 	    		   .orElseThrow(() -> new RuntimeException("Hubo un error ") );
 	    
 	   item.setCorreo(cliente.getCorreo());
 	   item.setTelefono(cliente.getTelefono());
 
 	  
		return commandRepositoryPort.save(item); 
	}
}
