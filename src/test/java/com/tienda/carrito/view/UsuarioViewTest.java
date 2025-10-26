package com.tienda.carrito.view;

import org.junit.Test;
import static org.junit.Assert.*;

public class UsuarioViewTest {

    @Test
    public void constructorYGettersFuncionan() {
        UsuarioView view = new UsuarioView(1L, "Sergio", "sergio@mail.com", "CLIENTE");

        assertEquals(Long.valueOf(1), view.getId());
        assertEquals("Sergio", view.getNombre());
        assertEquals("sergio@mail.com", view.getEmail());
        assertEquals("CLIENTE", view.getRol());
    }

    @Test
    public void settersFuncionanCorrectamente() {
        UsuarioView view = new UsuarioView();
        view.setNombre("Ana");
        view.setEmail("ana@mail.com");

        assertEquals("Ana", view.getNombre());
        assertEquals("ana@mail.com", view.getEmail());
    }
}
