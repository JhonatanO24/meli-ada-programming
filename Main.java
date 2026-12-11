package clase3_open_close_liskov.diseno_pagos;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        ProcesadorPagos procesador = new ProcesadorPagos();
        List<MetodoPago> metodos = List.of(
                new PSE(),
                new Efectivo(),
                new PuntosRappi(150.0),
                new Tarjeta(),
                new Binance(10)
        );

        for (MetodoPago metodo : metodos) {
            // Usamos en esta parte (algo nuevo) getClass().getSimpleName() para identificar en consola la implementación concreta
            // en tiempo de ejecución (ej. PuntosRappi) sin agregar métodos extra a las clases de pago
            // ni depender de nombres de paquetes largos.
            // Con monto 100.0 (menor o igual al tope 150.0 de PuntosRappi), todos retornan true.
            boolean resultado = procesador.ejecutarPago(metodo, 100.0);
            System.out.println(metodo.getClass().getSimpleName() + " -> " + resultado + " (esperado: true)");
        }
    }
}
