package com.transporte.patrones.estructurales.composite;

// Composite.
// La interfaz comun que nos deja tratar igual a un tramo suelto, que es la hoja,
// y a una ruta que agrupa varios tramos, que es el compuesto.
public interface ComponenteRuta {

    // Distancia total en km. Un tramo devuelve la suya y una ruta, la suma de todas.
    double distanciaKm();

    String describir();
}
