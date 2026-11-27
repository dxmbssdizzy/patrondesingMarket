package com.transporte.patrones.comportamiento.interpreter;

// Expresion terminal. Es una hoja de la gramatica, no se apoya en otras reglas.
// Se cumple cuando el envio es urgente.
public final class ReglaUrgente implements ExpresionReglaEnvio {

    @Override
    public boolean interpretar(ContextoEnvio contexto) {
        return contexto.esUrgente();
    }

    @Override
    public String texto() {
        return "URGENTE";
    }
}
