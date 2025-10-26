package com.tienda.carrito.service;

import com.tienda.carrito.entity.Pedido;
import com.tienda.carrito.repository.PedidoRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class PedidoServiceTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @InjectMocks
    private PedidoService pedidoService;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void listarTodos_debeRetornarPedidos() {
        Pedido p = new Pedido(1L, LocalDateTime.now(), 300.0, null, null);
        when(pedidoRepository.findAll()).thenReturn(List.of(p));

        List<Pedido> resultado = pedidoService.listarTodos();

        assertEquals(1, resultado.size());
        assertEquals(Double.valueOf(300.0), resultado.get(0).getTotal());
    }

    @Test
    public void guardar_debeRetornarPedidoGuardado() {
        Pedido p = new Pedido(null, LocalDateTime.now(), 150.0, null, null);
        when(pedidoRepository.save(p)).thenReturn(p);

        Pedido resultado = pedidoService.guardar(p);

        assertEquals(Double.valueOf(150.0), resultado.getTotal());
    }
}
