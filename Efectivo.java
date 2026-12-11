package clase3_open_close_liskov.diseno_pagos;

// Solo implementa MetodoPago: no emite comprobante digital ni requiere aprobacion bancaria externa.
public class Efectivo implements MetodoPago {

    @Override
    public boolean procesar(double monto) {
        if (monto <= 0) {
            return false;
        }
        System.out.printf("Efectivo contra entrega por %.2f%n", monto);
        return true;
    }
}