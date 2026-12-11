package clase3_open_close_liskov.diseno_pagos;

public class Tarjeta implements MetodoPago, ComprobanteDigital, AprobacionExterna, ConfirmacionInmediata {

    @Override
    public boolean procesar(double monto) {
        if (monto <= 0) {
            return false;
        }
        System.out.printf("Tarjeta cobrada por %.2f%n", monto);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "COMP-TARJ-001";
    }

    @Override
    public boolean requiereAprobacionExterna() {
        return true;
    }

    @Override
    public boolean estaConfirmado() {
        return true;
    }
}
