package com.transporte;

import com.transporte.app.Cliente;
import com.transporte.app.Entrada;
import com.transporte.app.Salida;
import com.transporte.app.SalidaGrafica;
import com.transporte.patrones.comportamiento.memento.Paquete;

// Punto de entrada del programa.
// No hace logica, solo junta las piezas y arranca. Primero corre la simulacion
// por consola con el Cliente y luego abre una ventana para seguir el estado de
// un envio en vivo. Toda la logica esta en el Cliente.
public final class Main {

    public static void main(String[] args) {
        Entrada entrada = new Entrada();
        Salida salida = new Salida();
        Cliente cliente = new Cliente(entrada, salida);
        cliente.ejecutar();

        // Ademas de la consola, abrimos la ventana de seguimiento de estado.
        Paquete paquete = new Paquete(entrada.numeroEnvio());
        SalidaGrafica salidaGrafica = new SalidaGrafica(paquete);
        salidaGrafica.mostrar();
    }
}
