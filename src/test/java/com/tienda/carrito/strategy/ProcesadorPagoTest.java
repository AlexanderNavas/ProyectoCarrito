package com.tienda.carrito.strategy;

import org.junit.Test;
import static org.junit.Assert.*;

public class ProcesadorPagoTest {

    @Test
    public void pagoEfectivo_debeProcesarCorrectamente() {
        ProcesadorPago procesador = new ProcesadorPago();
        procesador.setEstrategia(new PagoEfectivo());

        String resultado = procesador.ejecutarPago(100.0);
        assertEquals("Pago en efectivo procesado: Q100.0", resultado);
    }

    @Test
    public void pagoCredito_debeProcesarCorrectamente() {
        ProcesadorPago procesador = new ProcesadorPago();
        procesador.setEstrategia(new PagoTarjetaCredito());

        String resultado = procesador.ejecutarPago(150.0);
        assertEquals("Pago con tarjeta de crédito procesado: Q150.0", resultado);
    }

    @Test
    public void pagoDebito_debeProcesarCorrectamente() {
        ProcesadorPago procesador = new ProcesadorPago();
        procesador.setEstrategia(new PagoTarjetaDebito());

        String resultado = procesador.ejecutarPago(200.0);
        assertEquals("Pago con tarjeta de débito procesado: Q200.0", resultado);
    }

    @Test
    public void pagoPayPal_debeProcesarCorrectamente() {
        ProcesadorPago procesador = new ProcesadorPago();
        procesador.setEstrategia(new PagoPayPal());

        String resultado = procesador.ejecutarPago(250.0);
        assertEquals("Pago con PayPal procesado: Q250.0", resultado);
    }
}
