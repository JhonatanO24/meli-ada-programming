package clase3_open_close_liskov.diseno_pagos;

public class Binance implements MetodoPago, ComprobanteDigital, AprobacionExterna, ConfirmacionInmediata {

    private final int minutosConfirmacion;

    public Binance(int minutosConfirmacion) {
        if (minutosConfirmacion < 0) {
            throw new IllegalArgumentException("Los minutos de confirmacion no pueden ser negativos.");
        }
        this.minutosConfirmacion = minutosConfirmacion;
    }

    @Override
    public boolean procesar(double monto) {
        if (monto <= 0) {
            return false;
        }
        System.out.printf(
                "Binance pago cripto por %.2f (confirmacion en %d min)%n",
                monto,
                minutosConfirmacion
        );
        return true;
    }

    @Override
    public String generarComprobante() {
        return "COMP-BINANCE-001";
    }

    @Override
    public boolean requiereAprobacionExterna() {
        return true;
    }

    @Override
    public boolean estaConfirmado() {
        return minutosConfirmacion == 0;
    }
}
