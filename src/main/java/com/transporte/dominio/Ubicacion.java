package com.transporte.dominio;

// Un punto en el mapa, con su nombre y sus coordenadas.
// Es inmutable, una vez creado no cambia, asi que se puede compartir sin
// miedo entre varios objetos.
public final class Ubicacion {

    private final String nombre;
    private final double latitud;
    private final double longitud;

    public Ubicacion(String nombre, double latitud, double longitud) {
        this.nombre = nombre;
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public String getNombre() {
        return nombre;
    }

    public double getLatitud() {
        return latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
