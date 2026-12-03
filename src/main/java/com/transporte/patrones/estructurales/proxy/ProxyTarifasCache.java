package com.transporte.patrones.estructurales.proxy;

import java.util.HashMap;
import java.util.Map;

// Proxy.
// Un proxy de cache, tiene la misma interfaz que el servicio real y lo
// reemplaza sin que se note. Si una zona ya se consulto, devuelve el valor
// guardado y no vuelve a llamar al real. Asi nos ahorramos la consulta cara.
public final class ProxyTarifasCache implements ServicioTarifas {

    private final ServicioTarifas servicioReal;
    private final Map<String, Double> cache = new HashMap<>();

    private int consultasReales;
    private int consultasEnCache;

    public ProxyTarifasCache(ServicioTarifas servicioReal) {
        this.servicioReal = servicioReal;
    }

    @Override
    public double tarifaPorKm(String zona) {
        if (cache.containsKey(zona)) {
            consultasEnCache++;
            return cache.get(zona);
        }
        consultasReales++;
        double tarifa = servicioReal.tarifaPorKm(zona);
        cache.put(zona, tarifa);
        return tarifa;
    }

    // Cuantas veces toco ir al servicio real, la consulta cara.
    public int consultasReales() {
        return consultasReales;
    }

    // Cuantas veces la tarifa salio de la cache.
    public int consultasEnCache() {
        return consultasEnCache;
    }
}
