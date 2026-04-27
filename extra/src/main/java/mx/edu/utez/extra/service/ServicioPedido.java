package mx.edu.utez.extra.service;

import mx.edu.utez.extra.dto.PedidoDTO;
import mx.edu.utez.extra.model.Cliente;
import mx.edu.utez.extra.model.Pedido;
import mx.edu.utez.extra.model.pedidoEstado;
import mx.edu.utez.extra.repository.ClienteRepository;
import mx.edu.utez.extra.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServicioPedido {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private PedidoRepository pedidoRepository;


    public Pedido crearPedido(PedidoDTO dto) {
        Cliente cliente  = clienteRepository.findById(dto.getId()).orElseThrow();

         Pedido pedido = new Pedido();
        if (!Cliente.isActive()) {
            throw new RuntimeException("El cliente no esta activo");
        }
        if (dto.getDescripcion().isEmpty()) {
            throw new RuntimeException("la descripcion esta vacia");

            pedido.setEstado(pedidoEstado.CREADO);
}
    //2.-pedido
            public Pedido avanzarEstadoPedido (Integer id){
                Pedido pedido  = PedidoRepository.findById(dto.getId()).orElseThrow(() -> new RuntimeException("Pedido no existe"));
                if(pedido.getEstado() == pedidoEstado.CREADO){
                    pedido.setEstado(pedidoEstado.ENTREGADO);
                }  else if(pedido.getEstado() == pedidoEstado.ENTREGADO){
                    pedido.setEstado(pedidoEstado.CANCELADO);
                } else if(pedido.getEstado() == pedidoEstado.CANCELADO){ throw  new RuntimeException("pedido esta canecelado"); }
            } else{
                throw new RuntimeException("El pedido no existe");
            }
            return pedidoRepository.save(pedido);

        public Pedido cancelarPedido(Integer id, TicketEstado estado){
            Pedido pedido = pedidoRepository.findById(id).orElseThrow(()-> new RuntimeException("pedidp no existe"));
            if(pedido.getEstado() == pedidoEstado.CANCELADO){
                throw new RuntimeException("Ticket esta cerrado");
                pedido.setPrioridad(prioridad);
                return pedidoRepository.save(pedido);


        }

}
