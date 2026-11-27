package com.transporte.patrones.comportamiento.interpreter;

// Patron Interpreter.
// Define una gramatica para un mini lenguaje de reglas de recargo y da la forma
// de interpretar sus frases. En TransExpress la usamos para decidir si un envio
// lleva recargo segun una regla como urgente y fragil.
// Esta es la expresion abstracta, todas las reglas, terminales o no, la cumplen.
public interface ExpresionReglaEnvio {

    // Evalua la regla contra el contexto y dice si se cumple.
    boolean interpretar(ContextoEnvio contexto);

    // Arma de nuevo el texto de la regla, util para mostrarla en la salida.
    String texto();
}
