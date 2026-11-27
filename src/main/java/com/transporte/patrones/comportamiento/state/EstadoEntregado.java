package com.transporte.patrones.comportamiento.state;

public final class EstadoEntregado implements EstadoEnvio {

    @Override
    public EstadoEnvio siguiente() {
        return this; // estado final, aca ya no avanza mas
    }

    @Override
    public String nombre() {
        return "ENTREGADO";
    }

    @Override
    public boolean esFinal() {
        return true;
    }
}
