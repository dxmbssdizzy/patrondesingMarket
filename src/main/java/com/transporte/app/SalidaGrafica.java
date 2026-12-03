package com.transporte.app;

import com.transporte.patrones.comportamiento.memento.Paquete;
import javax.swing.SwingUtilities;

public final class SalidaGrafica {

    private final Paquete paquete;

    public SalidaGrafica(Paquete paquete) {
        this.paquete = paquete;
    }

    public void mostrar() {
        SwingUtilities.invokeLater(() -> new VentanaEstado(paquete).setVisible(true));
    }
}
