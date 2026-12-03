package com.transporte.app;

import com.transporte.patrones.comportamiento.command.AvanzarEnvioComando;
import com.transporte.patrones.comportamiento.command.PanelOperaciones;
import com.transporte.patrones.comportamiento.memento.Paquete;
import com.transporte.patrones.comportamiento.observer.ObservadorEnvio;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

// Ventana grafica sencilla que muestra el cambio de estado de un paquete.
// Es un observador del paquete, asi que cuando el estado cambia el paquete la
// avisa y ella refresca la pantalla. El boton Avanzar manda un comando y el
// boton Retroceder lo deshace. En una sola pantalla se ven cuatro patrones:
//  - State. El paquete pasa de CREADO a EN_RUTA a ENTREGADO.
//  - Command. Cada avance es un comando guardado en el historial del panel.
//  - Memento. El comando guarda una foto del estado para poder deshacer.
//  - Observer. La ventana se entera del cambio porque esta suscrita al paquete.
public final class VentanaEstado extends JFrame implements ObservadorEnvio {

    private final Paquete paquete;
    private final PanelOperaciones panel = new PanelOperaciones();

    private final JLabel etiquetaEstado = new JLabel("", SwingConstants.CENTER);
    private final JLabel registro = new JLabel("", SwingConstants.CENTER);
    private final JButton botonAvanzar = new JButton("Avanzar");
    private final JButton botonRetroceder = new JButton("Retroceder");

    public VentanaEstado(Paquete paquete) {
        super("TransExpress - Estado del envio");
        this.paquete = paquete;
        // La ventana se suscribe como observador del paquete.
        paquete.suscribir(this);

        construirInterfaz();
        refrescar("Envio " + paquete.numero() + " listo. Estado inicial.");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 240);
        setLocationRelativeTo(null);
    }

    private void construirInterfaz() {
        JLabel titulo = new JLabel("Envio en seguimiento", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 16f));
        titulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 4, 10));

        etiquetaEstado.setFont(etiquetaEstado.getFont().deriveFont(Font.BOLD, 28f));
        etiquetaEstado.setForeground(new Color(0x1F, 0x4E, 0x79));

        registro.setForeground(new Color(0x59, 0x59, 0x59));
        registro.setBorder(BorderFactory.createEmptyBorder(4, 10, 8, 10));

        JPanel centro = new JPanel(new BorderLayout());
        centro.add(etiquetaEstado, BorderLayout.CENTER);
        centro.add(registro, BorderLayout.SOUTH);

        JPanel botones = new JPanel(new GridLayout(1, 2, 8, 8));
        botones.setBorder(BorderFactory.createEmptyBorder(8, 10, 10, 10));
        botones.add(botonRetroceder);
        botones.add(botonAvanzar);

        botonAvanzar.addActionListener(e -> alAvanzar());
        botonRetroceder.addActionListener(e -> alRetroceder());

        add(titulo, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
    }

    // Avanza el estado enviando un comando al panel. El comando guarda su
    // respaldo (Memento) antes de ejecutar.
    private void alAvanzar() {
        panel.ejecutar(new AvanzarEnvioComando(paquete));
        refrescar("Avanzar: se ejecuto un comando.");
    }

    // Deshace el ultimo comando. El panel saca del historial y el comando
    // restaura la foto guardada. El avanzar notifica por Observer, pero el
    // deshacer no, asi que refrescamos la pantalla leyendo el estado actual.
    private void alRetroceder() {
        panel.deshacerUltimo();
        refrescar("Retroceder: se deshizo el ultimo comando.");
    }

    // Metodo del Observer. El paquete lo llama cuando avanza. Aqui solo
    // refrescamos la pantalla con el nuevo estado.
    @Override
    public void actualizar(String numeroEnvio, String nuevoEstado) {
        etiquetaEstado.setText(nuevoEstado);
        actualizarBotones();
    }

    private void refrescar(String mensaje) {
        etiquetaEstado.setText(paquete.estadoActual());
        registro.setText(mensaje);
        actualizarBotones();
    }

    // Boton Avanzar se apaga cuando ya se llego al estado final.
    private void actualizarBotones() {
        botonAvanzar.setEnabled(!paquete.estadoActual().equals("ENTREGADO"));
    }
}
