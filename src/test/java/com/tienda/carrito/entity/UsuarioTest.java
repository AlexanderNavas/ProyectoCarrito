package com.tienda.carrito.entity;

import org.junit.Test;
import static org.junit.Assert.*;

public class UsuarioTest {

    @Test
    public void constructorYGettersFuncionan() {
        Usuario usuario = new Usuario(1L, "Sergio", "sergio@mail.com", "1234", "CLIENTE", null);

        assertEquals(Long.valueOf(1), usuario.getId());
        assertEquals("Sergio", usuario.getNombre());
        assertEquals("sergio@mail.com", usuario.getEmail());
        assertEquals("1234", usuario.getContraseña());
        assertEquals("CLIENTE", usuario.getRol());
    }

    @Test
    public void settersFuncionan() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Ana");
        usuario.setEmail("ana@mail.com");

        assertEquals("Ana", usuario.getNombre());
        assertEquals("ana@mail.com", usuario.getEmail());
    }
}
