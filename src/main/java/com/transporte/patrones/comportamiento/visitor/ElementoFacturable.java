package com.transporte.patrones.comportamiento.visitor;

// Patron Visitor.
// Un elemento que acepta un visitante. Con el metodo aceptar puedo sumar
// operaciones nuevas sobre la jerarquia sin tocar las clases de los elementos.
public interface ElementoFacturable {

    double aceptar(VisitanteCobro visitante);
}
