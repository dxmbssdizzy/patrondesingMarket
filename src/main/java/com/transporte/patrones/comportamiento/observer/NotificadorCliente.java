package com.transporte.patrones.comportamiento.observer;

import java.util.function.Consumer;

// Observador concreto. Avisa al cliente por un canal, sea SMS, email o lo que sea.
// Un notificador por naturaleza produce salida, pero no imprime por su cuenta.
// Recibe a donde mandar la salida como un Consumer inyectado, asi la capa de
// salida sigue siendo el unico canal real que escribe en pantalla.
public final class NotificadorCliente implements ObservadorEnvio {

    private final String canal;
    private final Consumer<String> salida;

    public NotificadorCliente(String canal, Consumer<String> salida) {
        this.canal = canal;
        this.salida = salida;
    }

    @Override
    public void actualizar(String numeroEnvio, String nuevoEstado) {
        salida.accept("(" + canal + ") Envio " + numeroEnvio
                + " ahora esta: " + nuevoEstado);
    }
}
