package com.transporte.patrones.estructurales.proxy;

// La interfaz que comparten el servicio real y el proxy. El Proxy la necesita
// para poder sustituir al real sin que el cliente note nada.
public interface ServicioTarifas {

    // Consulta la tarifa por km de una zona. Hacemos de cuenta que es cara.
    double tarifaPorKm(String zona);
}
