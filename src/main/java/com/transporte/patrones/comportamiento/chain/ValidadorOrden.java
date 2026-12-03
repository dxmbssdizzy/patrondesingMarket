package com.transporte.patrones.comportamiento.chain;

import com.transporte.patrones.creacionales.builder.OrdenTransporte;

// Chain of Responsibility.
// Cada validador revisa su regla y, si todo va bien, le pasa la orden al
// siguiente de la cadena. Asi podemos agregar, quitar o reordenar validaciones
// sin tocar las demas.
public abstract class ValidadorOrden {

    private ValidadorOrden siguiente;

    public ValidadorOrden encadenar(ValidadorOrden siguiente) {
        this.siguiente = siguiente;
        return siguiente;
    }

    // Devuelve null si todo esta bien, o el mensaje de error si algo falla.
    public String validar(OrdenTransporte orden) {
        String error = revisar(orden);
        if (error != null) {
            return error;
        }
        if (siguiente != null) {
            return siguiente.validar(orden);
        }
        return null;
    }

    protected abstract String revisar(OrdenTransporte orden);
}
