package com.transporte.patrones.estructurales.facade;

import com.transporte.dominio.Ubicacion;
import com.transporte.patrones.estructurales.adapter.ServicioDistancia;
import com.transporte.patrones.estructurales.proxy.ServicioTarifas;

// Facade.
// Da una sola operacion sencilla, cotizar un envio, que esconde el lio de
// coordinar varios subsistemas, el calculo de distancia del Adapter y la consulta
// de tarifas del Proxy. El cliente solo habla con la fachada y no tiene que saber
// que hay detras.
public final class FachadaReservas {

    private final ServicioDistancia servicioDistancia;
    private final ServicioTarifas servicioTarifas;

    public FachadaReservas(ServicioDistancia servicioDistancia, ServicioTarifas servicioTarifas) {
        this.servicioDistancia = servicioDistancia;
        this.servicioTarifas = servicioTarifas;
    }

    public double cotizar(Ubicacion origen, Ubicacion destino, String zona) {
        double km = servicioDistancia.calcularKm(origen, destino);
        double tarifa = servicioTarifas.tarifaPorKm(zona);
        return km * tarifa;
    }
}
