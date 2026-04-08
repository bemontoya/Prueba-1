package com.example.QuickOrder.Service;

import com.example.QuickOrder.model.Pedido;
import com.example.QuickOrder.Repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository pedidoRepository;

    public Pedido getGuardarPedido(Pedido nuevoPedido) {
        if (nuevoPedido.getNombreCliente() == null || nuevoPedido.getNombreCliente().trim().isEmpty()) {
            throw new RuntimeException(("El nombre es obligatorio"));
        }
    }
}
