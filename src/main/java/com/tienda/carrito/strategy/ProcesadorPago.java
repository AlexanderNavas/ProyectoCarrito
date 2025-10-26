package com.tienda.carrito.strategy;

public class ProcesadorPago {
    private MetodoPagoStrategy estrategia;

    public void setEstrategia(MetodoPagoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public String ejecutarPago(double monto) {
        return estrategia.procesarPago(monto);
    }
}

