package com.transporte.patrones.estructurales.decorator;

// El servicio de envio pelado, sin extras.
public final class EnvioBasico implements ServicioEnvio {

    private final double costoBase;

    public EnvioBasico(double costoBase) {
        this.costoBase = costoBase;
    }

    @Override
    public double costo() {
        return costoBase;
    }

    @Override
    public String descripcion() {
        return "Envio basico";
    }
}
