package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoDto;
import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoProjection;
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
	
	// ==========================================================
		// MÉTODOS JOIN PARA PRÁCTICA (PROYECCIÓN E INTERFAZ vs RECORD)
		// ==========================================================

		// 1. Con Proyección de Interfaz (Alias mapeados directamente)
	@Query("""
			SELECT 
				c.id AS idCliente,
				c.razonSocial AS razonSocial,
				c.ruc AS ruc,
				p.id AS idPedido,
				p.total AS totalPedido,
				p.estado AS estadoPedido
			FROM Cliente c
			JOIN c.pedidos p
			WHERE c.estado = '1'
		""")
		List<ClientePedidoProjection> findClientePedidosProjection();
	
	// 2. Con Record DTO de Java 17 (Requiere FQDN / Ruta Completa)
		@Query("""
			SELECT new pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.dto.ClientePedidoDto(
				c.id,
				c.razonSocial,
				c.ruc,
				p.id,
				p.total,
				p.estado 
				 
			)
			FROM Cliente c
			JOIN c.pedidos p
			WHERE c.estado = '1'
		""")
		List<ClientePedidoDto> findClientePedidosRecord();
}
