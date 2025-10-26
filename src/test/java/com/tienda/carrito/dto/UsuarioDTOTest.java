// src/test/java/com/tienda/carrito/dto/UsuarioDTOTest.java
package com.tienda.carrito.dto;

import org.junit.Test;
import static org.junit.Assert.*;

public class UsuarioDTOTest {

    @Test
    public void constructorYGettersFuncionan() {
        UsuarioDTO dto = new UsuarioDTO("Sergio", "sergio@mail.com");

        assertEquals("Sergio", dto.getNombre());
        assertEquals("sergio@mail.com", dto.getEmail());
    }

    @Test
    public void settersFuncionanCorrectamente() {
        UsuarioDTO dto = new UsuarioDTO();
        dto.setNombre("Ana");
        dto.setEmail("ana@mail.com");

        assertEquals("Ana", dto.getNombre());
        assertEquals("ana@mail.com", dto.getEmail());
    }
}
