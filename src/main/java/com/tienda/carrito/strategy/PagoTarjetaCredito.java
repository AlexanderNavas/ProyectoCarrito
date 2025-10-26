package com.tienda.carrito.strategy;

public class PagoTarjetaCredito implements MetodoPagoStrategy {
    @Override
    public String procesarPago(double monto) {
        return "Pago con tarjeta de crédito procesado: Q" + monto;
    }
}
