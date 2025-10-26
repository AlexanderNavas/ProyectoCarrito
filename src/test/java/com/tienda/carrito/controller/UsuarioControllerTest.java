package com.tienda.carrito.controller;


import com.tienda.carrito.entity.Usuario;
import com.tienda.carrito.service.UsuarioService;
import org.junit.Before;
import org.junit.Test;
import org.mockito.*;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class UsuarioControllerTest {

    @Mock
    private UsuarioService usuarioService;

    @InjectMocks
    private UsuarioController usuarioController;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void obtenerTodos_debeRetornarUsuarios() {
        Usuario u = new Usuario(1L, "Sergio", "sergio@mail.com", "1234", "CLIENTE", null);
        when(usuarioService.listarTodos()).thenReturn(List.of(u));

        List<Usuario> resultado = usuarioController.obtenerTodos();

        assertEquals(1, resultado.size());
        assertEquals("Sergio", resultado.get(0).getNombre());
    }

    @Test
    public void crearUsuario_debeRetornarUsuarioGuardado() {
        Usuario u = new Usuario(null, "Ana", "ana@mail.com", "pass", "CLIENTE", null);
        when(usuarioService.guardar(u)).thenReturn(u);

        Usuario resultado = usuarioController.crearUsuario(u);

        assertEquals("Ana", resultado.getNombre());
    }
}
