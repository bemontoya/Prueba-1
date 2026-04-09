package com.example.QuickOrder.controller;

import com.example.QuickOrder.model.Estado;
import com.example.QuickOrder.model.Pedido;
import com.example.QuickOrder.Service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")

public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos(){
        return ResponseEntity.ok(pedidoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPorId(@PathVariable Long id){
        try{
            return ResponseEntity.ok(pedidoService.buscarPorId(id));
        } catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping
    public ResponseEntity<Pedido> crearPedido(@RequestBody Pedido nuevoPedido){
        try {
            Pedido creado = pedidoService.guardarPedido(nuevoPedido);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizarPedido(@PathVariable Long id, @RequestBody Pedido datosActualizados){
        try{
            Pedido actualizado = pedidoService.actualizarPedido(id, datosActualizados);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPediod(@PathVariable Long id){
        try{
            pedidoService.eliminarPedido(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Pedido>> filtrarPorEstado(@PathVariable Estado estado){
        return ResponseEntity.ok(pedidoService.filtrarPorEstado(estado));
    }
}
