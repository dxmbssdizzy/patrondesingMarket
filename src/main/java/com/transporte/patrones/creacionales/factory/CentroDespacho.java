package com.transporte.patrones.creacionales.factory;

// Factory Method.
// El centro de despacho sabe como asignar un vehiculo, pero no sabe cual.
// Eso lo decide cada centro concreto en crearVehiculo(). Asi el codigo que
// asigna no depende de clases concretas.
public abstract class CentroDespacho {

    // El metodo fabrica. Cada centro decide que vehiculo saca.
    protected abstract Vehiculo crearVehiculo();

    // Operacion de negocio que usa el vehiculo que fabrica el metodo de arriba.
    // Devuelve el vehiculo. Mostrarlo es cosa de la capa de salida.
    public Vehiculo asignarVehiculo() {
        return crearVehiculo();
    }
}
