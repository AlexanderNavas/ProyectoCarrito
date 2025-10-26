package com.tienda.carrito.controller;

import com.tienda.carrito.entity.Pedido;
import com.tienda.carrito.service.PedidoService;
import org.junit.Before;
import org.junit.Test;
import org.mockito.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class PedidoControllerTest {

    @Mock
    private PedidoService pedidoService;

    @InjectMocks
    private PedidoController pedidoController;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void obtenerTodos_debeRetornarPedidos() {
        Pedido p = new Pedido(1L, LocalDateTime.now(), 100.0, null, null);
        when(pedidoService.listarTodos()).thenReturn(List.of(p));

        List<Pedido> resultado = pedidoController.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals(Double.valueOf(100.0), resultado.get(0).getTotal());
    }

    @Test
    public void crearPedido_debeRetornarPedidoGuardado() {
        Pedido p = new Pedido(null, LocalDateTime.now(), 200.0, null, null);
        when(pedidoService.guardar(p)).thenReturn(p);

        Pedido resultado = pedidoController.crearPedido(p);

        assertEquals(Double.valueOf(200.0), resultado.getTotal());
    }
}
