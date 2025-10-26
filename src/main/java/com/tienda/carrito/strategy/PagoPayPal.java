package com.tienda.carrito.strategy;

public class PagoPayPal implements MetodoPagoStrategy {
    @Override
    public String procesarPago(double monto) {
        return "Pago con PayPal procesado: Q" + monto;
    }
}
