package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.ClienteEntity;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Long>{

	
	List<ClienteEntity> findByRazonSocialContaining(String razonSocial);
	
	@Query("select p from Cliente p where p.estado='1'")
	List<ClienteEntity> findAllCustom();
	
	@Query("select p from Cliente p where upper(p.razonSocial) like upper(:razonSocial) and  p.estado='1'")
	List<ClienteEntity> findByRazonSocialLike(@Param("razonSocial") String razonSocial);
	
	Optional<ClienteEntity> findByRuc(String ruc);

	@Query("select c from Cliente c where c.correo=:correo   and  c.estado='1'")
	List<ClienteEntity> findByCorreo(@Param("correo") String correo);
}
