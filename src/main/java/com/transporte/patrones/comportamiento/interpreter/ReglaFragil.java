package com.transporte.patrones.comportamiento.interpreter;

// Expresion terminal. Otra hoja de la gramatica.
// Se cumple cuando el envio es fragil.
public final class ReglaFragil implements ExpresionReglaEnvio {

    @Override
    public boolean interpretar(ContextoEnvio contexto) {
        return contexto.esFragil();
    }

    @Override
    public String texto() {
        return "FRAGIL";
    }
}
