package com.tienda.carrito.strategy;

public class PagoEfectivo implements MetodoPagoStrategy {
    @Override
    public String procesarPago(double monto) {
        return "Pago en efectivo procesado: Q" + monto;
    }
}
