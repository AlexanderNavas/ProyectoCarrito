package com.tienda.carrito.strategy;

public class PagoTarjetaDebito implements MetodoPagoStrategy {
    @Override
    public String procesarPago(double monto) {
        return "Pago con tarjeta de débito procesado: Q" + monto;
    }
}
