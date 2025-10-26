package com.tienda.carrito.dto;

import org.junit.Test;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.*;

public class PedidoDTOTest {

    @Test
    public void constructorYGettersFuncionan() {
        DetallePedidoDTO detalle = new DetallePedidoDTO(1L, 2, 100.0);
        PedidoDTO dto = new PedidoDTO(1L, LocalDateTime.of(2025, 10, 22, 22, 0), 200.0, List.of(detalle));

        assertEquals(Long.valueOf(1), dto.getUsuarioId());
        assertEquals(Double.valueOf(200.0), dto.getTotal());
        assertEquals(1, dto.getDetalles().size());
        assertEquals(Long.valueOf(1), dto.getDetalles().get(0).getProductoId());
    }

    @Test
    public void settersFuncionanCorrectamente() {
        PedidoDTO dto = new PedidoDTO();
        dto.setUsuarioId(2L);
        dto.setTotal(150.0);

        assertEquals(Long.valueOf(2), dto.getUsuarioId());
        assertEquals(Double.valueOf(150.0), dto.getTotal());
    }
}
