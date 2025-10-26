// src/test/java/com/tienda/carrito/dto/DetallePedidoDTOTest.java
package com.tienda.carrito.dto;

import org.junit.Test;
import static org.junit.Assert.*;

public class DetallePedidoDTOTest {

    @Test
    public void constructorYGettersFuncionan() {
        DetallePedidoDTO dto = new DetallePedidoDTO(1L, 2, 1200.0);

        assertEquals(Long.valueOf(1), dto.getProductoId());
        assertEquals(Integer.valueOf(2), dto.getCantidad());
        assertEquals(Double.valueOf(1200.0), dto.getPrecioUnitario());
    }

    @Test
    public void settersFuncionanCorrectamente() {
        DetallePedidoDTO dto = new DetallePedidoDTO();
        dto.setCantidad(3);
        dto.setPrecioUnitario(100.0);

        assertEquals(Integer.valueOf(3), dto.getCantidad());
        assertEquals(Double.valueOf(100.0), dto.getPrecioUnitario());
    }
}
