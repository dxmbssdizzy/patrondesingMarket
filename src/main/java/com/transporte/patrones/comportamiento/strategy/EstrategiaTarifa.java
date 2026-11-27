package com.transporte.patrones.comportamiento.strategy;

// Patron Strategy.
// Define una familia de algoritmos de calculo de precio que se pueden
// intercambiar. El contexto elige una estrategia en tiempo de ejecucion sin
// tocar su propio codigo, eso es el principio abierto cerrado de SOLID.
public interface EstrategiaTarifa {

    double calcular(double distanciaKm, double pesoKg);

    String nombre();
}
