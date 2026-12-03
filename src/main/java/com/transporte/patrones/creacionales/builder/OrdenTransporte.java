package com.transporte.patrones.creacionales.builder;

import com.transporte.dominio.Ubicacion;

// La orden de transporte, que es lo que arma el Builder.
// Es inmutable y solo se puede crear con su Builder, asi nos quitamos de
// encima el constructor con un monton de parametros que nadie entiende.
public final class OrdenTransporte {

    private final String cliente;
    private final Ubicacion origen;
    private final Ubicacion destino;
    private final double pesoKg;
    private final boolean fragil;
    private final boolean urgente;

    private OrdenTransporte(Builder builder) {
        this.cliente = builder.cliente;
        this.origen = builder.origen;
        this.destino = builder.destino;
        this.pesoKg = builder.pesoKg;
        this.fragil = builder.fragil;
        this.urgente = builder.urgente;
    }

    public String getCliente() {
        return cliente;
    }

    public Ubicacion getOrigen() {
        return origen;
    }

    public Ubicacion getDestino() {
        return destino;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public boolean esFragil() {
        return fragil;
    }

    public boolean esUrgente() {
        return urgente;
    }

    @Override
    public String toString() {
        return String.format("Orden[%s: %s -> %s, %.1f kg%s%s]",
                cliente, origen, destino, pesoKg,
                fragil ? ", fragil" : "",
                urgente ? ", urgente" : "");
    }

    // Builder.
    // Vamos armando la orden paso a paso, encadenando metodos, y al final
    // llamamos a construir(). Queda mucho mas claro que un constructor largo.
    public static final class Builder {

        private final String cliente;
        private final Ubicacion origen;
        private final Ubicacion destino;
        private double pesoKg;
        private boolean fragil;
        private boolean urgente;

        public Builder(String cliente, Ubicacion origen, Ubicacion destino) {
            this.cliente = cliente;
            this.origen = origen;
            this.destino = destino;
        }

        public Builder conPeso(double pesoKg) {
            this.pesoKg = pesoKg;
            return this;
        }

        public Builder fragil() {
            this.fragil = true;
            return this;
        }

        public Builder urgente() {
            this.urgente = true;
            return this;
        }

        public OrdenTransporte construir() {
            return new OrdenTransporte(this);
        }
    }
}
