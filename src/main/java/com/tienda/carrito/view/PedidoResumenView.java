package com.tienda.carrito.view;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResumenView {
    private Long pedidoId;
    private LocalDateTime fecha;
    private Double total;
    private String nombreUsuario;
}
