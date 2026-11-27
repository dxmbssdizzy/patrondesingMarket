package com.transporte.patrones.estructurales.bridge;

// En el Bridge, este es el lado de la implementacion, el medio fisico por el
// que viaja el envio, por ejemplo carretera o aire.
public interface MedioTransporte {
    String mover();
}
