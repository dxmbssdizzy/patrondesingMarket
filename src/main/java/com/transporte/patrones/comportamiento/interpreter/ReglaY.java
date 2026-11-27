package com.transporte.patrones.comportamiento.interpreter;

// Expresion no terminal. Combina dos reglas y solo se cumple cuando ambas se
// cumplen. Al guardar otras expresiones dentro arma el arbol de la gramatica.
public final class ReglaY implements ExpresionReglaEnvio {

    private final ExpresionReglaEnvio izquierda;
    private final ExpresionReglaEnvio derecha;

    public ReglaY(ExpresionReglaEnvio izquierda, ExpresionReglaEnvio derecha) {
        this.izquierda = izquierda;
        this.derecha = derecha;
    }

    @Override
    public boolean interpretar(ContextoEnvio contexto) {
        return izquierda.interpretar(contexto) && derecha.interpretar(contexto);
    }

    @Override
    public String texto() {
        return "(" + izquierda.texto() + " Y " + derecha.texto() + ")";
    }
}
