package clase3_open_close_liskov.diseno_pagos;

public class ProcesadorPagos {

    public boolean ejecutarPago(MetodoPago metodo, double monto) {
        if (metodo == null) {
            throw new IllegalArgumentException("El metodo de pago no puede ser nulo.");
        }
        boolean ok = metodo.procesar(monto);
        if (ok && metodo instanceof ComprobanteDigital comprobante) {
            System.out.println("Comprobante: " + comprobante.generarComprobante());
        }
        return ok;
    }
}
