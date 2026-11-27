package com.transporte.patrones.creacionales.prototype;

import com.transporte.dominio.Ubicacion;
import java.util.ArrayList;
import java.util.List;

// Prototype.
// En vez de armar una ruta desde cero, partimos de una ya hecha y la clonamos.
// clonar() crea una lista de paradas nueva e independiente. Las Ubicacion son
// inmutables, asi que podemos compartir sus referencias sin problema, no hace
// falta copiarlas una por una.
public final class PlantillaRuta {

    private String nombre;
    private final List<Ubicacion> paradas;

    public PlantillaRuta(String nombre) {
        this.nombre = nombre;
        this.paradas = new ArrayList<>();
    }

    // Constructor de copia, lo usa clonar().
    private PlantillaRuta(PlantillaRuta original) {
        this.nombre = original.nombre;
        this.paradas = new ArrayList<>(original.paradas);
    }

    public PlantillaRuta agregarParada(Ubicacion parada) {
        paradas.add(parada);
        return this;
    }

    public void renombrar(String nuevoNombre) {
        this.nombre = nuevoNombre;
    }

    public PlantillaRuta clonar() {
        return new PlantillaRuta(this);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Ubicacion> getParadas() {
        return List.copyOf(paradas);
    }

    @Override
    public String toString() {
        return nombre + " " + paradas;
    }
}
