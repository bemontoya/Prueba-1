package com.example.QuickOrder.Service;

import com.example.QuickOrder.model.Estado;
import com.example.QuickOrder.model.Pedido;
import com.example.QuickOrder.Repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository pedidoRepository;

    //Contador para el id
    private Long idCounter = 1L;

    public List <Pedido>listarTodos(){
        return pedidoRepository.listarPedidos();
    }

    public Pedido buscarPorId(Long id){
        Pedido encontrado = pedidoRepository.buscarPorId(id);
        if(encontrado == null){
            throw new RuntimeException("El pedido con ID " + id + " no existe.");
        }
        return encontrado;
    }

    public Pedido guardarPedido(Pedido nuevoPedido){
        // Validaciones de negocio
        validarDatos(nuevoPedido);

        //Asignacion automatica del id y de la fecha
        nuevoPedido.setId(idCounter++);
        nuevoPedido.setFechaPedido(LocalDate.now());

        //Se guardar en el repo
        return pedidoRepository.guardarPedido(nuevoPedido);

    }

    public Pedido actualizarPedido(Long id, Pedido datosActualizados){
        Pedido existente = buscarPorId(id);
        validarDatos(datosActualizados);

        datosActualizados.setId(id);
        datosActualizados.setFechaPedido(existente.getFechaPedido());

        return pedidoRepository.actualizarPedido(datosActualizados);
    }

    public void eliminarPedido(Long id){
        buscarPorId(id);
        pedidoRepository.eliminar(id);
    }

    public List<Pedido> filtrarPorEstado(Estado estado){
        return pedidoRepository.listarPedidos().stream()
                .filter(p -> p != null && estado.equals(p.getEstado()))
                .collect(Collectors.toList());
    }

    private void validarDatos(Pedido p){
        if (p.getNombreCliente() == null || p.getNombreCliente().isBlank())
            // Valida que el nombre del cliente no esté vacío
            throw new RuntimeException("Nombre del cliente es obligatorio");
        if (p.getMontoTotal() == null || p.getMontoTotal() <= 0)
            // Valida que el monto ingresado sea mayor a 0
            throw new RuntimeException("El monto debe ser mayor a cero");
    }

}
