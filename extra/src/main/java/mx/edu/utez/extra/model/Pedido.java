package mx.edu.utez.extra.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="pedidos")
@Getter
@Setter
@NoArgsConstructor
public class Pedido {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
    private String descripcion;
    private int total;
    private pedidoEstado estado;

    @ManyToOne
    @JoinColumn(name="cliente_id")
    private Integer cliente;
}
