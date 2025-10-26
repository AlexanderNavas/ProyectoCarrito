package com.tienda.carrito.service;


import com.tienda.carrito.entity.Producto;
import com.tienda.carrito.repository.ProductoRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.*;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @InjectMocks
    private ProductoService productoService;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void listarTodos_debeRetornarListaDeProductos() {
        Producto p1 = new Producto(1L, "Laptop", "Dell", 1200.0, 5);
        Producto p2 = new Producto(2L, "Mouse", "Logitech", 25.0, 20);

        when(productoRepository.findAll()).thenReturn(Arrays.asList(p1, p2));

        List<Producto> resultado = productoService.listarTodos();

        assertEquals(2, resultado.size());
        assertEquals("Laptop", resultado.get(0).getNombre());
    }

    @Test
    public void guardar_debeRetornarProductoGuardado() {
        Producto producto = new Producto(null, "Teclado", "Mecánico", 45.0, 10);
        when(productoRepository.save(producto)).thenReturn(producto);

        Producto resultado = productoService.guardar(producto);

        assertNotNull(resultado);
        assertEquals("Teclado", resultado.getNombre());
    }
}
