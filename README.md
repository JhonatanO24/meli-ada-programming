# Diseño de Métodos de Pago (Principios SOLID: O y L)

## Contexto del problema
Como equipo técnico encargado del módulo de pagos (escenario tipo Rappi), el objetivo era diseñar una arquitectura flexible que permita incorporar nuevos medios de pago sin tener que modificar la lógica central del procesador cada vez que surge una nueva opción, garantizando además que cualquier método pueda usarse de forma predecible y segura bajo un contrato común.

---

## 1. Métodos de pago seleccionados y reglas que podrían romper Liskov (L)

Para este diseño se definieron **5 métodos de pago** realistas y se identificó en cada uno qué comportamiento particular rompería el principio de Sustitución de Liskov si se forzara una herencia rígida:

| Método de pago | Regla particular | Cómo rompería Liskov (L) si se diseña mal |
| :--- | :--- | :--- |
| **PSE** | Requiere redirección y aprobación externa del banco. | Si lanzara una excepción al intentar cobro directo sin pasar por un flujo acoplado al procesador. |
| **Efectivo** | Pago contra entrega; no genera comprobante digital. | Si heredara un método obligatorio `generarComprobante()` y lanzara `RuntimeException` al invocarlo. |
| **PuntosRappi** | Tiene un monto máximo permitido para canje. | Si al superar el tope lanzara una excepción inesperada en lugar de rechazar el pago devolviendo `false`. |
| **Tarjeta** | Emite comprobante digital y tiene confirmación inmediata tras validación. | Si fallara en tiempo de ejecución ante límites o validaciones en vez de respetar el retorno `boolean` del contrato. |
| **Binance (Cripto)** | Tarda unos minutos en confirmar en red (no es confirmación inmediata). | Si bloqueara o lanzara error al llamar `procesar(monto)` por no estar confirmada al instante. |

---

## 2. ¿Por qué diseñamos esta solución así?

1. **Separación de contratos pequeños (Interfaces específicas):**
    * `MetodoPago` define únicamente lo que **todos** los métodos saben hacer: `boolean procesar(double monto)`.
    * Las capacidades opcionales se separaron en interfaces independientes: `ComprobanteDigital`, `LimiteMonto`, `AprobacionExterna` y `ConfirmacionInmediata`. De esta forma, `Efectivo` no está obligado a implementar comprobantes digitales ni `PuntosRappi` a simular confirmaciones inmediatas que no le corresponden.

2. **Validación limpia de casos límite sin romper contratos:**
    * En implementaciones con restricciones como `PuntosRappi`, si el monto es `<= 0` o supera `montoMaximo`, el método `procesar(monto)` retorna `false` de manera controlada en lugar de lanzar excepciones que rompan el flujo de quien invoca `MetodoPago`.

3. **Desacoplamiento en `ProcesadorPagos`:**
    * `ProcesadorPagos` depende exclusivamente de la abstracción `MetodoPago` y consulta capacidades extra (`ComprobanteDigital`) solo cuando el pago fue exitoso, eliminando cadenas `if / else if` por tipo de pago.

---

## 3. ¿Qué deja L (Liskov Substitution) y qué deja O (Open/Closed)?

* **¿Qué deja L (Liskov Substitution)?**
  Garantiza que cualquier clase que implemente `MetodoPago` (`PSE`, `Efectivo`, `PuntosRappi`, `Tarjeta` o `Binance`) pueda sustituir al tipo base al ejecutar `procesar(100.0)` haciendo exactamente lo esperado: intentar procesar el monto y devolver `true` o `false` sin lanzar excepciones inesperadas por reglas particulares. Al sacar `generarComprobante()` y demás capacidades a interfaces separadas, ninguna implementación se ve forzada a romper el contrato del padre.

* **¿Qué deja O (Open/Closed)?**
  Permite que el sistema esté **abierto a la extensión y cerrado a la modificación**. Si mañana se necesita agregar un nuevo medio de pago (por ejemplo, Nequi o Daviplata), basta con crear una nueva clase que implemente `MetodoPago` (y las interfaces opcionales que apliquen) sin tocar una sola línea de `ProcesadorPagos`.

---


## 4. Diagrama de Clases
<img width="4378" height="1798" alt="mermaid-diagram-2026-12-10-120135" src="https://github.com/user-attachments/assets/ca150c0e-7a96-4b76-b8b4-84f7a0039ed2" />

---

## Hecho por

Emilio, Sarith, Jhonatan
