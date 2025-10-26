package com.tienda.carrito.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {
    private Long usuarioId;
    private LocalDateTime fecha;
    private Double total;
    private List<DetallePedidoDTO> detalles;
}
