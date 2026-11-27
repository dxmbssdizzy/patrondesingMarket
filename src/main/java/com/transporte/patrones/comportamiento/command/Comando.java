package com.transporte.patrones.comportamiento.command;

// Command.
// Mete una operacion dentro de un objeto, asi la podemos ejecutar, deshacer y
// guardar en un historial. El que la ejecuta no sabe que hace cada comando.
public interface Comando {

    void ejecutar();

    void deshacer();
}
