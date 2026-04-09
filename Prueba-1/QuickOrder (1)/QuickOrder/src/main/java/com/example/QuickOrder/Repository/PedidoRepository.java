package com.example.QuickOrder.Repository;

import com.example.QuickOrder.model.Pedido;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;


@Repository
public class PedidoRepository {
    private final List<Pedido> pedidos = new ArrayList<>();


    //Metodo para listar pedidos
    public List<Pedido> listarPedidos (){return pedidos;}

    //Metodo para guardar los pedidos
    public Pedido guardarPedido(Pedido nuevoPedido){
        pedidos.add(nuevoPedido);
        return nuevoPedido;
    }

    //Metodo para buscar pedido por id
    public Pedido buscarPorId(Long id){
        for(Pedido p : pedidos){
            if(p.getId().equals(id)){
                return p;
            }
        }
        return null;
    }

    //Actualizar pedido
    public Pedido actualizarPedido(Pedido pedidoActualizado) {
        for(int i = 0; i<pedidos.size(); i++){
            if(pedidos.get(i).getId().equals(pedidoActualizado.getId())){
                pedidos.set(i, pedidoActualizado);
                return pedidoActualizado;
            }
        }
        return null;
    }

    //Eliminar pedido
    public void eliminar(Long id){
        pedidos.removeIf(p -> p.getId().equals(id));
    }
}
