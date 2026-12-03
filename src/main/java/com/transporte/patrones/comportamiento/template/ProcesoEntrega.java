package com.transporte.patrones.comportamiento.template;

import java.util.ArrayList;
import java.util.List;

// Patron Template Method.
// En el metodo procesar fijo el esqueleto del proceso de entrega y dejo que las
// subclases cambien los pasos concretos como recoger o transportar. El metodo
// plantilla es final para que nadie altere el orden de los pasos.
public abstract class ProcesoEntrega {

    // Metodo plantilla. Fija el orden de los pasos y devuelve lo que hizo cada
    // uno para que la capa de salida lo muestre. No imprime.
    public final List<String> procesar() {
        List<String> pasos = new ArrayList<>();
        pasos.add(recoger());
        pasos.add(transportar());
        pasos.add(confirmar());
        return pasos;
    }

    protected abstract String recoger();

    protected abstract String transportar();

    // Paso comun a todas las entregas.
    private String confirmar() {
        return "Entrega confirmada y firmada.";
    }
}
