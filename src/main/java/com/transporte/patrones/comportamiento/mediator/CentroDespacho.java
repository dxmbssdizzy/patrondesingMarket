package com.transporte.patrones.comportamiento.mediator;

// Mediator.
// Define como se hablan los conductores. En vez de que cada uno conozca a
// todos los demas, todos hablan solo con el mediador, que reparte los mensajes.
public interface CentroDespacho {

    void registrar(Conductor conductor);

    void enviar(String mensaje, Conductor emisor);
}
