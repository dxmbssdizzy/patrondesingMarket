package com.transporte.patrones.comportamiento.memento;

import com.transporte.patrones.comportamiento.state.EstadoEnvio;

// Patron Memento.
// Guarda una foto del estado interno de un paquete, o sea su estado de envio,
// sin dejar ver los detalles. Solo el paquete que lo creo puede volver a leerlo,
// asi el encapsulamiento queda intacto.
public final class MementoPaquete {

    private final EstadoEnvio estado;

    public MementoPaquete(EstadoEnvio estado) {
        this.estado = estado;
    }

    EstadoEnvio getEstado() {
        return estado;
    }
}
