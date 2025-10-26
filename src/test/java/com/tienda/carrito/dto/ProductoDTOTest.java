package com.tienda.carrito.dto;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProductoDTOTest {

    @Test
    public void constructorYGettersFuncionanCorrectamente() {
        ProductoDTO dto = new ProductoDTO("Laptop", 1200.0);

        assertEquals("Laptop", dto.getNombre());
        assertEquals(Double.valueOf(1200.0), dto.getPrecio());
    }

    @Test
    public void settersFuncionanCorrectamente() {
        ProductoDTO dto = new ProductoDTO();
        dto.setNombre("Mouse");
        dto.setPrecio(25.0);

        assertEquals("Mouse", dto.getNombre());
        assertEquals(Double.valueOf(25.0), dto.getPrecio());
    }
}
