package com.transporte;

import com.transporte.app.VentanaEstado;
import com.transporte.patrones.comportamiento.memento.Paquete;
import javax.swing.SwingUtilities;

// Punto de entrada de la version grafica. Abre una ventana para seguir el
// cambio de estado de un paquete con botones de avanzar y retroceder.
// El Main de consola sigue siendo com.transporte.Main, este es aparte.
public final class MainVentana {

    public static void main(String[] args) {
        Paquete paquete = new Paquete("ENV-0001");
        SwingUtilities.invokeLater(() -> new VentanaEstado(paquete).setVisible(true));
    }
}
