package com.tienda.carrito.controller;

import com.tienda.carrito.entity.DetallePedido;
import com.tienda.carrito.service.DetallePedidoService;
import org.junit.Before;
import org.junit.Test;
import org.mockito.*;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class DetallePedidoControllerTest {

    @Mock
    private DetallePedidoService detalleService;

    @InjectMocks
    private DetallePedidoController detalleController;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void obtenerTodos_debeRetornarDetalles() {
        DetallePedido d = new DetallePedido(1L, 2, 100.0, null, null);
        when(detalleService.listarTodos()).thenReturn(List.of(d));

        List<DetallePedido> resultado = detalleController.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals(Integer.valueOf(2), resultado.get(0).getCantidad());
    }

    @Test
    public void crearDetalle_debeRetornarDetalleGuardado() {
        DetallePedido d = new DetallePedido(null, 1, 50.0, null, null);
        when(detalleService.guardar(d)).thenReturn(d);

        DetallePedido resultado = detalleController.crearDetalle(d);

        assertEquals(Double.valueOf(50.0), resultado.getPrecioUnitario());
    }
}
