package mx.edu.utez.extra.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PedidoDTO {
    private Integer id;
    private String descripcion;
    private Double total;

}
