package com.transporte.patrones.comportamiento.mediator;

import java.util.ArrayList;
import java.util.List;

// El mediador concreto, reparte por radio el mensaje de un conductor a todos
// los demas que esten registrados.
public final class CentroDespachoRadio implements CentroDespacho {

    private final List<Conductor> conductores = new ArrayList<>();

    @Override
    public void registrar(Conductor conductor) {
        conductores.add(conductor);
    }

    // Los conductores registrados, solo para leerlos desde la salida.
    public List<Conductor> conductores() {
        return List.copyOf(conductores);
    }

    @Override
    public void enviar(String mensaje, Conductor emisor) {
        for (Conductor conductor : conductores) {
            if (conductor != emisor) {
                conductor.recibir(mensaje);
            }
        }
    }
}
