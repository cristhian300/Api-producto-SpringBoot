package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity(name = "Cliente")
@Table(name = "CLIENTE")
public class ClienteEntity implements Serializable{

	private static final long serialVersionUID = -866057335536880098L;

	@Id
	@Column(name = "ID_CLIENTE")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqCliente")
	@SequenceGenerator(sequenceName = "SEQ_CLIENTE", allocationSize = 1, name = "seqCliente")
	private Long id;
	
	@Column(name = "RAZON_SOCIAL")
	private String razonSocial;

	@Column(name = "RUC")
	private String ruc;

	@Column(name = "DIRECCION")
	private String direccion;

	@Column(name = "TELEFONO")
	private String telefono;
	
	@Column(name = "CORREO")
	private String correo;
	
	@Column(name = "ESTADO")
	private String estado;
	
	// Agrega esto dentro de tu ClienteEntity:

	@OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
	private List<PedidoEntity> pedidos;

}
