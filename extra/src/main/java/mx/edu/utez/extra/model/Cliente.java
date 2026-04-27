package mx.edu.utez.extra.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="clientes")
@Getter
@Setter
@NoArgsConstructor
public class Cliente {
   @Id
   @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
   private String nombre;
   private Boolean activo;
}
