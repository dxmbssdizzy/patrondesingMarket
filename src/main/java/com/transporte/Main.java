package com.transporte;

import com.transporte.app.Cliente;
import com.transporte.app.Entrada;
import com.transporte.app.Salida;

// Punto de entrada del programa.
// No hace logica, solo junta las piezas Entrada, Salida y Cliente, y arranca.
// Toda la logica esta en el Cliente.
public final class Main {

    public static void main(String[] args) {
        Entrada entrada = new Entrada();
        Salida salida = new Salida();
        Cliente cliente = new Cliente(entrada, salida);
        cliente.ejecutar();
    }
}
