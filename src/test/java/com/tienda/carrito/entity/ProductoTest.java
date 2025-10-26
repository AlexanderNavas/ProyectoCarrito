package com.tienda.carrito.entity;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoTest {

    @Test
    public void constructorYGettersFuncionan() {
        Producto producto = new Producto(1L, "Laptop", "Dell", 1200.0, 5);

        assertEquals(Long.valueOf(1), producto.getId());
        assertEquals("Laptop", producto.getNombre());
        assertEquals("Dell", producto.getDescripcion());
        assertEquals(Double.valueOf(1200.0), producto.getPrecio());
        assertEquals(Integer.valueOf(5), producto.getStock());
    }

    @Test
    public void settersFuncionanCorrectamente() {
        Producto producto = new Producto();
        producto.setNombre("Mouse");
        producto.setPrecio(25.0);

        assertEquals("Mouse", producto.getNombre());
        assertEquals(Double.valueOf(25.0), producto.getPrecio());
    }
}
