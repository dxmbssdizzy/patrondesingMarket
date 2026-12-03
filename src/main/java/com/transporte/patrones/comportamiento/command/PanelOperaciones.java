package com.transporte.patrones.comportamiento.command;

import java.util.ArrayDeque;
import java.util.Deque;

// El invocador del Command, ejecuta comandos y los guarda en un historial para
// poder deshacer el ultimo. No sabe que hace cada comando por dentro.
public final class PanelOperaciones {

    private final Deque<Comando> historial = new ArrayDeque<>();

    public void ejecutar(Comando comando) {
        comando.ejecutar();
        historial.push(comando);
    }

    public void deshacerUltimo() {
        if (!historial.isEmpty()) {
            historial.pop().deshacer();
        }
    }
}
