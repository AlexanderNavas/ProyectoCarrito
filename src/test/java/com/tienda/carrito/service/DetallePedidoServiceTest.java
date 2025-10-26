package com.tienda.carrito.service;

import com.tienda.carrito.entity.DetallePedido;
import com.tienda.carrito.repository.DetallePedidoRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.*;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class DetallePedidoServiceTest {

    @Mock
    private DetallePedidoRepository detalleRepository;

    @InjectMocks
    private DetallePedidoService detalleService;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void listarTodos_debeRetornarDetalles() {
        DetallePedido detalle = new DetallePedido(1L, 2, 100.0, null, null);
        when(detalleRepository.findAll()).thenReturn(List.of(detalle));

        List<DetallePedido> resultado = detalleService.listarTodos();

        assertEquals(1, resultado.size());
        assertEquals(Integer.valueOf(2), resultado.get(0).getCantidad());
    }

    @Test
    public void guardar_debeRetornarDetalleGuardado() {
        DetallePedido detalle = new DetallePedido(null, 1, 50.0, null, null);
        when(detalleRepository.save(detalle)).thenReturn(detalle);

        DetallePedido resultado = detalleService.guardar(detalle);

        assertEquals(Double.valueOf(50.0), resultado.getPrecioUnitario());
    }
}
