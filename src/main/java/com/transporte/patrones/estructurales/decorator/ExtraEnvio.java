package com.transporte.patrones.estructurales.decorator;

// El decorador base, envuelve un ServicioEnvio y le pasa las llamadas.
// Cada subclase le suma su propio costo y su texto al del servicio que envuelve.
public abstract class ExtraEnvio implements ServicioEnvio {

    protected final ServicioEnvio envuelto;

    protected ExtraEnvio(ServicioEnvio envuelto) {
        this.envuelto = envuelto;
    }
}
