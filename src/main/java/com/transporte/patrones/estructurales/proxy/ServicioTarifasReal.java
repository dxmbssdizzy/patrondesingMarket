package com.transporte.patrones.estructurales.proxy;

// El servicio de verdad. Simula una consulta cara, como si fuera a un sistema remoto.
public final class ServicioTarifasReal implements ServicioTarifas {

    @Override
    public double tarifaPorKm(String zona) {
        // Operacion cara de mentira. Mostrar algo es cosa de la capa de salida.
        return switch (zona) {
            case "centro" -> 1.2;
            case "periferia" -> 1.8;
            default -> 1.5;
        };
    }
}
