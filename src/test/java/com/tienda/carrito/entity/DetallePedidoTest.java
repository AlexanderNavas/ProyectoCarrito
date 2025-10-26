package com.tienda.carrito.entity;

import org.junit.Test;
import static org.junit.Assert.*;

public class DetallePedidoTest {

    @Test
    public void constructorYGettersFuncionan() {
        Producto producto = new Producto(1L, "Laptop", "Dell", 1200.0, 5);
        DetallePedido detalle = new DetallePedido(1L, 2, 1200.0, null, producto);

        assertEquals(Integer.valueOf(2), detalle.getCantidad());
        assertEquals("Laptop", detalle.getProducto().getNombre());
    }

    @Test
    public void settersFuncionan() {
        DetallePedido detalle = new DetallePedido();
        detalle.setCantidad(3);
        detalle.setPrecioUnitario(100.0);

        assertEquals(Integer.valueOf(3), detalle.getCantidad());
        assertEquals(Double.valueOf(100.0), detalle.getPrecioUnitario());
    }
}
