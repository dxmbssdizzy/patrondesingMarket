package com.transporte.patrones.estructurales.flyweight;

// Flyweight.
// Guarda la parte que se comparte de un modelo de vehiculo, o sea marca, modelo y
// consumo. Muchas unidades de la flota apuntan al mismo objeto de estos para
// no repetir el dato y ahorrar memoria.
public final class ModeloVehiculo {

    private final String marca;
    private final String modelo;
    private final double consumoLitrosPorKm;

    public ModeloVehiculo(String marca, String modelo, double consumoLitrosPorKm) {
        this.marca = marca;
        this.modelo = modelo;
        this.consumoLitrosPorKm = consumoLitrosPorKm;
    }

    public String descripcion() {
        return marca + " " + modelo;
    }

    public double consumoLitrosPorKm() {
        return consumoLitrosPorKm;
    }
}
