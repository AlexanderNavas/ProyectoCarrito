package com.tienda.carrito.factory;

public class PermisoEscritura extends Permiso {
    @Override
    public String getDescripcion() {
        return "Permiso de solo escritura";
    }
}
