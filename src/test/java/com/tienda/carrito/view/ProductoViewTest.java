package com.tienda.carrito.view;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoViewTest {

    @Test
    public void constructorYGettersFuncionan() {
        ProductoView view = new ProductoView(1L, "Laptop", 1200.0, 5);

        assertEquals(Long.valueOf(1), view.getId());
        assertEquals("Laptop", view.getNombre());
        assertEquals(Double.valueOf(1200.0), view.getPrecio());
        assertEquals(Integer.valueOf(5), view.getStock());
    }

    @Test
    public void settersFuncionanCorrectamente() {
        ProductoView view = new ProductoView();
        view.setNombre("Mouse");
        view.setPrecio(25.0);

        assertEquals("Mouse", view.getNombre());
        assertEquals(Double.valueOf(25.0), view.getPrecio());
    }
}
