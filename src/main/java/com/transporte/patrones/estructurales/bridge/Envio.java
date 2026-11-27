package com.transporte.patrones.estructurales.bridge;

// Bridge.
// Este es el lado de la abstraccion, el tipo de envio. Guarda un MedioTransporte
// y le deja a el la parte fisica del traslado.
// Asi el tipo de envio, nacional o internacional, y el medio, terrestre o aereo,
// crecen cada uno por su lado, sin tener que crear una clase por cada combinacion.
public abstract class Envio {

    protected final MedioTransporte medio;

    protected Envio(MedioTransporte medio) {
        this.medio = medio;
    }

    public abstract String entregar();
}
