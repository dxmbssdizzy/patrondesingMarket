package com.transporte.patrones.comportamiento.observer;

// Patron Observer.
// Un suscriptor al que avisan cuando el envio que observa cambia de estado.
public interface ObservadorEnvio {

    void actualizar(String numeroEnvio, String nuevoEstado);
}
