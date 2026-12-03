package com.transporte.app;

import com.transporte.patrones.comportamiento.memento.Paquete;
import javax.swing.SwingUtilities;

// Capa de presentacion grafica, el equivalente de Salida pero con ventana.
// Encapsula el arranque de la interfaz para que quien la inicialice no tenga
// que saber nada de Swing. Main solo crea el paquete y le pide a esta clase que
// se muestre.
public final class SalidaGrafica {

    private final Paquete paquete;

    public SalidaGrafica(Paquete paquete) {
        this.paquete = paquete;
    }

    // Lanza la ventana en el hilo de eventos de Swing, como corresponde.
    public void mostrar() {
        SwingUtilities.invokeLater(() -> new VentanaEstado(paquete).setVisible(true));
    }
}
