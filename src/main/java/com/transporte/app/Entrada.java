package com.transporte.app;

import com.transporte.dominio.Ubicacion;

// Aqui viven todos los datos del programa.
// El Cliente los pide y no se entera de donde salen. Por ahora son valores
// fijos de ejemplo, pero manana podriamos leerlos de consola o de un archivo
// y no habria que tocar nada mas.
public final class Entrada {

    public Ubicacion bodegaCentral() {
        return new Ubicacion("Bodega Central", 10.0, -66.9);
    }

    public Ubicacion casaCliente() {
        return new Ubicacion("Casa del Cliente", 10.5, -66.5);
    }

    public String nombreCliente() {
        return "Ana Perez";
    }

    public double pesoPaqueteKg() {
        return 12.5;
    }

    public boolean paqueteUrgente() {
        return true;
    }

    public boolean paqueteFragil() {
        return true;
    }

    public String zonaTarifa() {
        return "centro";
    }

    public double distanciaEjemploKm() {
        return 15.0;
    }

    public String numeroEnvio() {
        return "ENV-0001";
    }

    public java.util.List<String> unidadesFlota() {
        return java.util.List.of("Moto AB-123", "Furgoneta CD-456", "Camion EF-789");
    }

    public java.util.List<String> nombresConductores() {
        return java.util.List.of("Luis", "Marta", "Pedro");
    }

    public String mensajeRadio() {
        return "Trafico en la autopista, tomen la ruta 2";
    }
}
