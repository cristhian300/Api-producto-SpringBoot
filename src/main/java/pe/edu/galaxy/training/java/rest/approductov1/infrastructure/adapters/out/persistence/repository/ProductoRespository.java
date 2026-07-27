package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity.Producto;

@Repository
public interface ProductoRespository extends JpaRepository<Producto, Long>{

	
	@Query("select p from Producto p where p.estado='1'") //JPQL <> SQL
	List<Producto> findAllCustom();
	
	@Query("select p from Producto p where upper(p.nombre) like upper(:nombre) and  p.estado='1'")
	List<Producto> findByNombreLike(@Param("nombre") String nombre);
	
	
}
