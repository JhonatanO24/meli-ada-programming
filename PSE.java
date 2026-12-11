package clase3_open_close_liskov.diseno_pagos;

public class PSE implements MetodoPago, ComprobanteDigital, AprobacionExterna {

    @Override
    public boolean procesar(double monto) {
        if (monto <= 0) {
            return false;
        }
        System.out.printf("PSE iniciando pago por %.2f%n", monto);
        return true;
    }

    @Override
    public String generarComprobante() {
        return "COMP-PSE-001";
    }

    @Override
    public boolean requiereAprobacionExterna() {
        return true;
    }
}
