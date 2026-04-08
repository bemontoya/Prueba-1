package com.example.QuickOrder.Repository;

import com.example.QuickOrder.model.Pedido;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;


@Repository
public class PedidoRepository {
    private final List<Pedido> pedidos = new ArrayList<>();

    public PedidoRepository(){
        pedidos.add(new Pedido("Maria Torres","2x Empanada de pino, 1x Bebida 500ml", "PENDIENTE", "DELIVERY", 5800 ));
    }

    //Metodo para listar pedidos
    public List<Pedido> listarPedidos (){return pedidos;}

    //Metodo para guardar los pedidos
    public Pedido guardarPedido(Pedido nuevoPedido){
        pedidos.add(nuevoPedido);
        return nuevoPedido;
    }

    //Metodo para buscar pedido por id
    public Pedido buscarPorId(Long id){
        for(Pedido pedido : pedidos){
            if(id != null && id.equals(pedido.getId())){
                return pedido;
            }
        }
        return null;
    }

    //Actualizar pedido
    public Pedido actualizarPedido(Pedido pedido) {
        for (int i = 0; i < pedidos.size(); i++) {
            Pedido p = pedidos.get(i);
            // Comparación segura de Long usando equals
            if (p.getId().equals(pedido.getId())) {

                // Actualiza los campos permitidos (fechaPedido no se toca)
                p.setNombreCliente(pedido.getNombreCliente());
                p.setDescripcion(pedido.getDescripcion());
                p.setEstado(pedido.getEstado());
                p.setTipopedido(pedido.getTipopedido());
                p.setMontoTotal(pedido.getMontoTotal());

                pedidos.set(i, p); // reemplaza el objeto en la lista
                return p;
            }
        }
        return null; // no se encontró el pedido
    }

    public void eliminar(Long id){
        Pedido pedido = buscarPorId(id);
        if(pedido != null){
            pedidos.remove(pedido);
        }
    }
}
