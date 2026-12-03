package com.transporte.patrones.comportamiento.interpreter;

// Expresion no terminal. Combina dos reglas y se cumple cuando al menos una se
// cumple. Igual que ReglaY, es una rama del arbol de la gramatica.
public final class ReglaO implements ExpresionReglaEnvio {

    private final ExpresionReglaEnvio izquierda;
    private final ExpresionReglaEnvio derecha;

    public ReglaO(ExpresionReglaEnvio izquierda, ExpresionReglaEnvio derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    @Override
    public boolean interpretar(ContextoEnvio contexto) {
        return izquierda.interpretar(contexto) || derecha.interpretar(contexto);
    }

    @Override
    public String texto() {
        return "(" + izquierda.texto() + " O " + derecha.texto() + ")";
    }
}
