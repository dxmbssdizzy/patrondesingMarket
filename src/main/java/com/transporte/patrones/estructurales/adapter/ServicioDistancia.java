package com.transporte.patrones.estructurales.adapter;

import com.transporte.dominio.Ubicacion;

// Lo que nuestra aplicacion espera para calcular distancias.
// En el Adapter esto seria el Target, la interfaz con la que queremos trabajar.
public interface ServicioDistancia {

    // Distancia en kilometros entre dos ubicaciones.
    double calcularKm(Ubicacion origen, Ubicacion destino);
}
