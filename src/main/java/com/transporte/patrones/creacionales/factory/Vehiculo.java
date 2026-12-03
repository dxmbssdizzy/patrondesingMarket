package com.transporte.patrones.creacionales.factory;

// Un vehiculo de la flota.
// Es el producto que fabrican el Factory Method y el Abstract Factory.
public interface Vehiculo {

    String descripcion();

    // Cuanto puede cargar, en kilos.
    int capacidadKg();
}
