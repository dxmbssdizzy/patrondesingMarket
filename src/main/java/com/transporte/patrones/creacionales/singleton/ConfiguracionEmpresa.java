package com.transporte.patrones.creacionales.singleton;

// Singleton.
// Solo queremos una configuracion de la empresa en todo el programa, y que
// cualquiera pueda llegar a ella.
//
// Uso el truco del holder, la instancia se crea la primera vez que alguien
// la pide, es segura entre hilos y no necesito synchronized. Ademas es
// inmutable, asi que no se vuelve una variable global que todos puedan tocar.
public final class ConfiguracionEmpresa {

    private final String nombreEmpresa;
    private final String moneda;

    private ConfiguracionEmpresa() {
        this.nombreEmpresa = "TransExpress";
        this.moneda = "USD";
    }

    private static final class Holder {
        private static final ConfiguracionEmpresa INSTANCIA = new ConfiguracionEmpresa();
    }

    public static ConfiguracionEmpresa getInstancia() {
        return Holder.INSTANCIA;
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public String getMoneda() {
        return moneda;
    }
}
