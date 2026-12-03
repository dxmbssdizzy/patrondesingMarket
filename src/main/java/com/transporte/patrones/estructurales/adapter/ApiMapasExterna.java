package com.transporte.patrones.estructurales.adapter;

// La libreria de mapas de un tercero. No la podemos cambiar, trabaja con
// coordenadas crudas y devuelve metros, no con lo que usamos nosotros.
// En el Adapter este es el Adaptee.
public final class ApiMapasExterna {

    public double distanciaEnMetros(double latA, double lonA, double latB, double lonB) {
        // Cuenta sencilla, una distancia euclidea escalada, suficiente para el ejemplo.
        double dLat = latA - latB;
        double dLon = lonA - lonB;
        return Math.sqrt(dLat * dLat + dLon * dLon) * 111_000;
    }
}
