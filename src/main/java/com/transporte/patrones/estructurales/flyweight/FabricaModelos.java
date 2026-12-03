package com.transporte.patrones.estructurales.flyweight;

import java.util.HashMap;
import java.util.Map;

// La fabrica de flyweights, se asegura de que cada modelo se cree una sola vez
// y se reutilice. Si el modelo ya esta en la cache, devuelve el mismo objeto.
public final class FabricaModelos {

    private final Map<String, ModeloVehiculo> cache = new HashMap<>();

    public ModeloVehiculo obtener(String marca, String modelo, double consumoLitrosPorKm) {
        String clave = marca + "|" + modelo;
        return cache.computeIfAbsent(clave,
                k -> new ModeloVehiculo(marca, modelo, consumoLitrosPorKm));
    }

    public int modelosCreados() {
        return cache.size();
    }
}
