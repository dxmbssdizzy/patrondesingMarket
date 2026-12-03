package com.transporte;

import com.transporte.app.SalidaGrafica;
import com.transporte.patrones.comportamiento.memento.Paquete;

// Punto de entrada de la version grafica. Solo junta las piezas y arranca.
// No sabe nada de Swing, eso vive en SalidaGrafica. El Main de consola sigue
// siendo com.transporte.Main, este es aparte.
public final class MainVentana {

    public static void main(String[] args) {
        Paquete paquete = new Paquete("ENV-0001");
        SalidaGrafica salidaGrafica = new SalidaGrafica(paquete);
        salidaGrafica.mostrar();
    }
}
