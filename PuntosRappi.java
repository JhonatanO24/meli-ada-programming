package clase3_open_close_liskov.diseno_pagos;

public class PuntosRappi implements MetodoPago, LimiteMonto, ComprobanteDigital {

    private final double montoMaximo;

    public PuntosRappi(double montoMaximo) {
        if (montoMaximo <= 0) {
            throw new IllegalArgumentException("El monto maximo debe ser mayor que cero.");
        }
        this.montoMaximo = montoMaximo;
    }

    @Override
    public boolean procesar(double monto) {
        // Caso limite: si supera el montoMaximo, rechaza con false sin romper el contrato.
        if (monto <= 0 || monto > montoMaximo) {
            System.out.printf("PuntosRappi rechazo monto %.2f (max %.2f)%n", monto, montoMaximo);
            return false;
        }
        System.out.printf("PuntosRappi canjeados por %.2f%n", monto);
        return true;
    }

    @Override
    public double getMontoMaximo() {
        return montoMaximo;
    }

    @Override
    public String generarComprobante() {
        return "COMP-PUNTOS-001";
    }
}
