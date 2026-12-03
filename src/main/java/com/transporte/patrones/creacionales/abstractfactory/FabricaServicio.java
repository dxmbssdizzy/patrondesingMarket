package com.transporte.patrones.creacionales.abstractfactory;

import com.transporte.patrones.creacionales.factory.Vehiculo;

// Abstract Factory.
// Crea una familia entera de productos que van juntos, vehiculo mas embalaje,
// sin que el cliente conozca las clases concretas. Cada fabrica concreta se
// encarga de que la pareja combine, por ejemplo el premium siempre junta
// furgoneta con embalaje premium.
public interface FabricaServicio {

    Vehiculo crearVehiculo();

    Embalaje crearEmbalaje();
}
