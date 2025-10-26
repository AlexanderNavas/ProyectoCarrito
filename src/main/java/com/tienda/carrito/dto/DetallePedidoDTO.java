package com.tienda.carrito.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedidoDTO {
    private Long productoId;
    private Integer cantidad;
    private Double precioUnitario;
}
