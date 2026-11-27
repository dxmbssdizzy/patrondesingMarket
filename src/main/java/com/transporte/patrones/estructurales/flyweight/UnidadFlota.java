package com.transporte.patrones.estructurales.flyweight;

// Junta la parte propia de cada unidad, la placa, con una referencia al
// flyweight ModeloVehiculo, que es la parte compartida.
public final class UnidadFlota {

    private final String placa;
    private final ModeloVehiculo modelo;

    public UnidadFlota(String placa, ModeloVehiculo modelo) {
        this.placa = placa;
        this.modelo = modelo;
    }

    public String descripcion() {
        return "[" + placa + "] " + modelo.descripcion();
    }
}
