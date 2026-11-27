package com.transporte.app;

// Esta es la unica clase que escribe en consola.
// Ningun patron imprime por su cuenta, todos devuelven datos y el Cliente
// se los pasa a Salida para que los muestre. Si algun dia quisieramos escribir
// a un archivo o a una interfaz grafica, solo tocariamos aqui.
public final class Salida {

    public void titulo(String texto) {
        System.out.println("===== " + texto + " =====\n");
    }

    public void seccion(String texto) {
        System.out.println("--- " + texto + " ---");
    }

    // Una linea de un patron, la etiqueta entre corchetes y el mensaje.
    public void patron(String patron, String mensaje) {
        System.out.println("  [" + patron + "] " + mensaje);
    }

    // Una linea de detalle, mas metida, para los sub-pasos de un patron.
    public void detalle(String mensaje) {
        System.out.println("    " + mensaje);
    }

    public void linea(String texto) {
        System.out.println(texto);
    }

    public void saltoLinea() {
        System.out.println();
    }

    // Devuelve un canal de salida que se puede inyectar donde haga falta
    // un destino de mensajes, por ejemplo el notificador del Observer, sin
    // que esa clase quede atada a Salida.
    public java.util.function.Consumer<String> canal(String patron) {
        return mensaje -> patron(patron, mensaje);
    }
}
