package com.transporte.patrones.comportamiento.state;

// Patron State.
// Es un estado del ciclo de vida del envio. Cada estado concreto sabe cual es
// el siguiente y como se llama, asi la transicion vive en los estados y no en
// un switch enorme lleno de if.
public interface EstadoEnvio {

    // Devuelve el estado al que se avanza. Si ya es el final se devuelve a si mismo.
    EstadoEnvio siguiente();

    String nombre();

    boolean esFinal();
}
