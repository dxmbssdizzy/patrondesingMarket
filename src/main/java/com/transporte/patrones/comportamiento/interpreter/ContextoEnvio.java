package com.transporte.patrones.comportamiento.interpreter;

// El contexto que interpretan las expresiones. Guarda los datos del envio que
// las reglas van a mirar, como si fuera urgente o fragil.
public final class ContextoEnvio {

    private final boolean urgente;
    private final boolean fragil;

    public ContextoEnvio(boolean urgente, boolean fragil) {
        this.urgente = urgente;
        this.fragil = fragil;
    }

    public boolean esUrgente() {
        return urgente;
    }

    public boolean esFragil() {
        return fragil;
    }
}
