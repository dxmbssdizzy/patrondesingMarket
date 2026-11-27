package com.transporte.patrones.estructurales.decorator;

// Decorator.
// El componente base, un servicio de envio con su costo y su descripcion.
// Los decoradores le van sumando extras envolviendolo.
public interface ServicioEnvio {

    double costo();

    String descripcion();
}
