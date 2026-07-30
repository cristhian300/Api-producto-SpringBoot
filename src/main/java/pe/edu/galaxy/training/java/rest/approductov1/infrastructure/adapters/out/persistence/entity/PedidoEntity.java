package pe.edu.galaxy.training.java.rest.approductov1.infrastructure.adapters.out.persistence.entity;

import java.io.Serializable;
import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity(name = "Pedido")
@Table(name = "PEDIDO")
public class PedidoEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "ID_PEDIDO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seqPedido")
    @SequenceGenerator(sequenceName = "SEQ_PEDIDO", allocationSize = 1, name = "seqPedido")
    private Long id;

    @Column(name = "FECHA")
    private LocalDate fecha;

    @Column(name = "TOTAL")
    private Double total;

    @Column(name = "ESTADO")
    private String estado;

    // --- RELACIÓN CON CLIENTE ---
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CLIENTE") // Nombre de la FK en la tabla PEDIDO
    private ClienteEntity cliente;
}
