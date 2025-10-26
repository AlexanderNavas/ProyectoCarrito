package com.tienda.carrito.factory;

public class PermisoLectura extends Permiso {
    @Override
    public String getDescripcion() {
        return "Permiso de solo lectura";
    }
}
