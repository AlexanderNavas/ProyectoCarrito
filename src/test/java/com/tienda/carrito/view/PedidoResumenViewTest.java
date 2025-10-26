package com.tienda.carrito.view;

import org.junit.Test;
import java.time.LocalDateTime;
import static org.junit.Assert.*;

public class PedidoResumenViewTest {

    @Test
    public void constructorYGettersFuncionan() {
        LocalDateTime fecha = LocalDateTime.of(2025, 10, 23, 19, 0);
        PedidoResumenView view = new PedidoResumenView(10L, fecha, 300.0, "Sergio");

        assertEquals(Long.valueOf(10), view.getPedidoId());
        assertEquals(fecha, view.getFecha());
        assertEquals(Double.valueOf(300.0), view.getTotal());
        assertEquals("Sergio", view.getNombreUsuario());
    }

    @Test
    public void settersFuncionanCorrectamente() {
        PedidoResumenView view = new PedidoResumenView();
        view.setTotal(150.0);
        view.setNombreUsuario("Ana");

        assertEquals(Double.valueOf(150.0), view.getTotal());
        assertEquals("Ana", view.getNombreUsuario());
    }
}
