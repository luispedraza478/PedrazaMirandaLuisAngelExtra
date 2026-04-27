package mx.edu.utez.extra.repository;

import mx.edu.utez.extra.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface PedidoRepository extends JpaRepository<Pedido, Integer>{
}
