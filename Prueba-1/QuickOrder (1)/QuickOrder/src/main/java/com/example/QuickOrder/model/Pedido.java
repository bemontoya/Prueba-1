package com.example.QuickOrder.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Pedido {
    private Long id;
    private String nombreCliente;
    private String descripcion;
    private Estado estado;
    private TipoPedido tipopedido;
    private Double montoTotal;
    private LocalDate fechaPedido;

}
