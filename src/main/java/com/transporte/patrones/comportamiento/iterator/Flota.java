package com.transporte.patrones.comportamiento.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

// Iterator.
// La flota es una coleccion que da un iterador para recorrer sus unidades sin
// mostrar como estan guardadas por dentro. Implementa Iterable para poder usar
// el for-each de Java, que es lo natural.
public final class Flota implements Iterable<String> {

    private final List<String> unidades = new ArrayList<>();

    public void agregar(String unidad) {
        unidades.add(unidad);
    }

    @Override
    public Iterator<String> iterator() {
        return new IteradorFlota();
    }

    // El iterador que recorre las unidades en orden.
    private final class IteradorFlota implements Iterator<String> {

        private int indice = 0;

        @Override
        public boolean hasNext() {
            return indice < unidades.size();
        }

        @Override
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No hay más unidades en la flota");
            }
            return unidades.get(indice++);
        }
    }
}
