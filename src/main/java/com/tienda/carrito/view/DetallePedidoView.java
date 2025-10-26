package com.tienda.carrito.view;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedidoView {
    private String nombreProducto;
    private Integer cantidad;
    private Double precioUnitario;
}
