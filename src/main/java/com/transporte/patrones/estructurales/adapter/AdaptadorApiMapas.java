package com.transporte.patrones.estructurales.adapter;

import com.transporte.dominio.Ubicacion;

// Adapter.
// Adapta la ApiMapasExterna, que trabaja con coordenadas crudas y metros, a la
// interfaz que usa nuestra aplicacion, con ubicaciones y kilometros. El resto del sistema ni
// se entera de que por debajo hay una API de un tercero.
public final class AdaptadorApiMapas implements ServicioDistancia {

    private final ApiMapasExterna apiExterna;

    public AdaptadorApiMapas(ApiMapasExterna apiExterna) {
        this.apiExterna = apiExterna;
    }

    @Override
    public double calcularKm(Ubicacion origen, Ubicacion destino) {
        double metros = apiExterna.distanciaEnMetros(
                origen.getLatitud(), origen.getLongitud(),
                destino.getLatitud(), destino.getLongitud());
        return metros / 1000.0;
    }
}
