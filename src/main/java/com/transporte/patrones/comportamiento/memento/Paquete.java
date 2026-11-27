package com.transporte.patrones.comportamiento.memento;

import com.transporte.patrones.comportamiento.observer.ObservadorEnvio;
import com.transporte.patrones.comportamiento.state.EstadoCreado;
import com.transporte.patrones.comportamiento.state.EstadoEnvio;
import java.util.ArrayList;
import java.util.List;

// Paquete en transito. Esta clase es el punto donde se juntan tres patrones de
// comportamiento.
//  - Observer. Es el sujeto observable, avisa a sus observadores cada vez que
//    cambia de estado.
//  - State. Delega su ciclo de vida, de CREADO a EN_RUTA a ENTREGADO, en objetos
//    EstadoEnvio.
//  - Memento. Es el originator que crea y restaura un MementoPaquete.
public final class Paquete {

    private final String numero;
    private EstadoEnvio estado;
    private final List<ObservadorEnvio> observadores = new ArrayList<>();

    public Paquete(String numero) {
        this.numero = numero;
        this.estado = new EstadoCreado();
    }

    // Observer

    public void suscribir(ObservadorEnvio observador) {
        observadores.add(observador);
    }

    private void notificar() {
        for (ObservadorEnvio observador : observadores) {
            observador.actualizar(numero, estado.nombre());
        }
    }

    // State

    public void avanzar() {
        if (estado.esFinal()) {
            return;
        }
        estado = estado.siguiente();
        notificar();
    }

    public String estadoActual() {
        return estado.nombre();
    }

    // Memento

    public MementoPaquete guardar() {
        return new MementoPaquete(estado);
    }

    public void restaurar(MementoPaquete memento) {
        // Restaura el estado. La presentacion la hace la capa de salida.
        this.estado = memento.getEstado();
    }

    public String numero() {
        return numero;
    }
}
