package com.tienda.carrito.view;

import org.junit.Test;
import static org.junit.Assert.*;

public class DetallePedidoViewTest {

    @Test
    public void constructorYGettersFuncionan() {
        DetallePedidoView view = new DetallePedidoView("Laptop", 2, 1200.0);

        assertEquals("Laptop", view.getNombreProducto());
        assertEquals(Integer.valueOf(2), view.getCantidad());
        assertEquals(Double.valueOf(1200.0), view.getPrecioUnitario());
    }

    @Test
    public void settersFuncionanCorrectamente() {
        DetallePedidoView view = new DetallePedidoView();
        view.setNombreProducto("Mouse");
        view.setCantidad(1);
        view.setPrecioUnitario(25.0);

        assertEquals("Mouse", view.getNombreProducto());
        assertEquals(Integer.valueOf(1), view.getCantidad());
        assertEquals(Double.valueOf(25.0), view.getPrecioUnitario());
    }
}
