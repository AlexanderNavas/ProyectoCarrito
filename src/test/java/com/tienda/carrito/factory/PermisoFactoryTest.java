package com.tienda.carrito.factory;

import org.junit.Test;
import static org.junit.Assert.*;

public class PermisoFactoryTest {

    @Test
    public void crearPermisoLectura_debeRetornarInstanciaCorrecta() {
        Permiso permiso = PermisoFactory.crearPermiso("lectura");
        assertTrue(permiso instanceof PermisoLectura);
        assertEquals("Permiso de solo lectura", permiso.getDescripcion());
    }

    @Test
    public void crearPermisoEscritura_debeRetornarInstanciaCorrecta() {
        Permiso permiso = PermisoFactory.crearPermiso("escritura");
        assertTrue(permiso instanceof PermisoEscritura);
        assertEquals("Permiso de solo escritura", permiso.getDescripcion());
    }

    @Test
    public void crearPermisoLecturaEscritura_debeRetornarInstanciaCorrecta() {
        Permiso permiso = PermisoFactory.crearPermiso("lectura_escritura");
        assertTrue(permiso instanceof PermisoLecturaEscritura);
        assertEquals("Permiso de lectura y escritura", permiso.getDescripcion());
    }

    @Test(expected = IllegalArgumentException.class)
    public void crearPermisoTipoInvalido_debeLanzarExcepcion() {
        PermisoFactory.crearPermiso("admin");
    }
}
