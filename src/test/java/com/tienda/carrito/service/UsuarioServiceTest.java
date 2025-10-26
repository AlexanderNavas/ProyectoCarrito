package com.tienda.carrito.service;

import com.tienda.carrito.entity.Usuario;
import com.tienda.carrito.repository.UsuarioRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.*;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void listarTodos_debeRetornarUsuarios() {
        Usuario u = new Usuario(1L, "Sergio", "sergio@mail.com", "1234", "CLIENTE", null);
        when(usuarioRepository.findAll()).thenReturn(List.of(u));

        List<Usuario> resultado = usuarioService.listarTodos();

        assertEquals(1, resultado.size());
    }

    @Test
    public void buscarPorEmail_debeRetornarUsuario() {
        Usuario u = new Usuario(1L, "Sergio", "sergio@mail.com", "1234", "CLIENTE", null);
        when(usuarioRepository.findByEmail("sergio@mail.com")).thenReturn(u);

        Usuario resultado = usuarioService.buscarPorEmail("sergio@mail.com");

        assertEquals("Sergio", resultado.getNombre());
    }
}
