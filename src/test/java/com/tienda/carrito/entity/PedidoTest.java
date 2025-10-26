package com.tienda.carrito.entity;

import org.junit.Test;
import java.time.LocalDateTime;
import static org.junit.Assert.*;

public class PedidoTest {

    @Test
    public void constructorYGettersFuncionan() {
        Usuario usuario = new Usuario(1L, "Sergio", "sergio@mail.com", "1234", "CLIENTE", null);
        Pedido pedido = new Pedido(1L, LocalDateTime.now(), 250.0, usuario, null);

        assertEquals(Long.valueOf(1), pedido.getId());
        assertEquals(Double.valueOf(250.0), pedido.getTotal());
        assertEquals("Sergio", pedido.getUsuario().getNombre());
    }

    @Test
    public void settersFuncionan() {
        Pedido pedido = new Pedido();
        pedido.setTotal(500.0);

        assertEquals(Double.valueOf(500.0), pedido.getTotal());
    }
}
