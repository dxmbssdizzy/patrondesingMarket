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

    private void alAvanzar() {
        panel.ejecutar(new AvanzarEnvioComando(paquete));
        refrescar("Avanzar: se ejecuto un comando.");
    }

    private void alRetroceder() {
        panel.deshacerUltimo();
        refrescar("Retroceder: se deshizo el ultimo comando.");
    }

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

    private void actualizarBotones() {
        botonAvanzar.setEnabled(!paquete.estadoActual().equals("ENTREGADO"));
    }
}
