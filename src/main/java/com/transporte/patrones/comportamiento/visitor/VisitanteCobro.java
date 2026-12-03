package com.transporte.patrones.comportamiento.visitor;

// Visitante. Declara una operacion por cada tipo concreto de elemento.
// Aca calcula cuanto se cobra por cada tipo de servicio.
public interface VisitanteCobro {

    double visitarEnvioLocal(EnvioLocal envio);

    double visitarEnvioInternacional(EnvioInternacional envio);
}
