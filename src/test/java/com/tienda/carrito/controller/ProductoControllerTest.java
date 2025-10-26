package com.tienda.carrito.controller;

import com.tienda.carrito.entity.Producto;
import com.tienda.carrito.service.ProductoService;
import org.junit.Before;
import org.junit.Test;
import org.mockito.*;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class ProductoControllerTest {

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private ProductoController productoController;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void obtenerTodos_debeRetornarListaDeProductos() {
        Producto producto = new Producto(1L, "Monitor", "Samsung", 300.0, 8);
        when(productoService.listarTodos()).thenReturn(List.of(producto));

        List<Producto> resultado = productoController.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals("Monitor", resultado.get(0).getNombre());
    }

    @Test
    public void crearProducto_debeRetornarProductoCreado() {
        Producto producto = new Producto(null, "SSD", "Kingston", 80.0, 15);
        when(productoService.guardar(producto)).thenReturn(producto);

        Producto resultado = productoController.crearProducto(producto);

        assertNotNull(resultado);
        assertEquals("SSD", resultado.getNombre());
    }
}
