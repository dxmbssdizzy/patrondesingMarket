package com.transporte.app;

import com.transporte.dominio.Ubicacion;
import com.transporte.patrones.creacionales.abstractfactory.Embalaje;
import com.transporte.patrones.creacionales.abstractfactory.FabricaServicio;
import com.transporte.patrones.creacionales.abstractfactory.FabricaServicioPremium;
import com.transporte.patrones.creacionales.builder.OrdenTransporte;
import com.transporte.patrones.creacionales.factory.CentroDespachoUrbano;
import com.transporte.patrones.creacionales.factory.Vehiculo;
import com.transporte.patrones.creacionales.prototype.PlantillaRuta;
import com.transporte.patrones.creacionales.singleton.ConfiguracionEmpresa;
import com.transporte.patrones.estructurales.adapter.AdaptadorApiMapas;
import com.transporte.patrones.estructurales.adapter.ApiMapasExterna;
import com.transporte.patrones.estructurales.adapter.ServicioDistancia;
import com.transporte.patrones.estructurales.bridge.EnvioNacional;
import com.transporte.patrones.estructurales.bridge.TransporteAereo;
import com.transporte.patrones.estructurales.composite.ComponenteRuta;
import com.transporte.patrones.estructurales.composite.RutaCompuesta;
import com.transporte.patrones.estructurales.composite.Tramo;
import com.transporte.patrones.estructurales.decorator.ConEntregaUrgente;
import com.transporte.patrones.estructurales.decorator.ConSeguro;
import com.transporte.patrones.estructurales.decorator.EnvioBasico;
import com.transporte.patrones.estructurales.decorator.ServicioEnvio;
import com.transporte.patrones.estructurales.facade.FachadaReservas;
import com.transporte.patrones.estructurales.flyweight.FabricaModelos;
import com.transporte.patrones.estructurales.flyweight.ModeloVehiculo;
import com.transporte.patrones.estructurales.flyweight.UnidadFlota;
import com.transporte.patrones.estructurales.proxy.ProxyTarifasCache;
import com.transporte.patrones.estructurales.proxy.ServicioTarifasReal;
import com.transporte.patrones.comportamiento.chain.ValidadorDestino;
import com.transporte.patrones.comportamiento.chain.ValidadorOrden;
import com.transporte.patrones.comportamiento.chain.ValidadorPeso;
import com.transporte.patrones.comportamiento.command.AvanzarEnvioComando;
import com.transporte.patrones.comportamiento.command.PanelOperaciones;
import com.transporte.patrones.comportamiento.interpreter.ContextoEnvio;
import com.transporte.patrones.comportamiento.interpreter.ExpresionReglaEnvio;
import com.transporte.patrones.comportamiento.interpreter.ReglaFragil;
import com.transporte.patrones.comportamiento.interpreter.ReglaUrgente;
import com.transporte.patrones.comportamiento.interpreter.ReglaY;
import com.transporte.patrones.comportamiento.iterator.Flota;
import com.transporte.patrones.comportamiento.mediator.CentroDespachoRadio;
import com.transporte.patrones.comportamiento.mediator.Conductor;
import com.transporte.patrones.comportamiento.memento.Paquete;
import com.transporte.patrones.comportamiento.observer.NotificadorCliente;
import com.transporte.patrones.comportamiento.strategy.EstrategiaTarifa;
import com.transporte.patrones.comportamiento.strategy.TarifaPorDistancia;
import com.transporte.patrones.comportamiento.strategy.TarifaPorPeso;
import com.transporte.patrones.comportamiento.template.EntregaEconomica;
import com.transporte.patrones.comportamiento.template.EntregaExpress;
import com.transporte.patrones.comportamiento.template.ProcesoEntrega;
import com.transporte.patrones.comportamiento.visitor.ElementoFacturable;
import com.transporte.patrones.comportamiento.visitor.EnvioInternacional;
import com.transporte.patrones.comportamiento.visitor.EnvioLocal;
import com.transporte.patrones.comportamiento.visitor.VisitanteFacturacion;
import java.util.List;

// El Cliente es el que lleva la logica del programa.
// Usa los patrones para simular el envio y va pidiendo los datos a Entrada
// y mandando a Salida lo que hay que mostrar. Asi la logica no se mezcla
// con la entrada ni con la salida, cada cosa en su sitio.
public final class Cliente {

    private final Entrada entrada;
    private final Salida salida;

    public Cliente(Entrada entrada, Salida salida) {
        this.entrada = entrada;
        this.salida = salida;
    }

    // Aqui arranca todo. Main llama a este metodo.
    public void ejecutar() {
        ConfiguracionEmpresa config = ConfiguracionEmpresa.getInstancia();
        salida.titulo(config.getNombreEmpresa() + " - Simulacion de un envio");

        creacionales();
        estructurales();
        comportamiento();

        salida.titulo("Fin de la simulacion");
    }

    // ---------------------------------------------------------------------
    // PATRONES CREACIONALES
    // ---------------------------------------------------------------------
    private void creacionales() {
        salida.seccion("Creacionales");

        Ubicacion bodega = entrada.bodegaCentral();
        Ubicacion cliente = entrada.casaCliente();

        // Singleton. La config de la empresa es la misma en todo el programa.
        ConfiguracionEmpresa config = ConfiguracionEmpresa.getInstancia();
        salida.patron("Singleton", "Empresa: " + config.getNombreEmpresa()
                + " | Moneda: " + config.getMoneda());

        // Builder. Armamos la orden paso a paso, con sus extras.
        OrdenTransporte orden = new OrdenTransporte.Builder(entrada.nombreCliente(), bodega, cliente)
                .conPeso(entrada.pesoPaqueteKg())
                .fragil()
                .urgente()
                .construir();
        salida.patron("Builder", orden.toString());

        // Factory Method. El centro urbano decide que vehiculo toca.
        Vehiculo vehiculo = new CentroDespachoUrbano().asignarVehiculo();
        salida.patron("Factory Method", "Asignado: " + vehiculo.descripcion()
                + " (" + vehiculo.capacidadKg() + " kg)");

        // Abstract Factory. El servicio premium entrega una familia que combina.
        FabricaServicio fabrica = new FabricaServicioPremium();
        Vehiculo vehiculoPremium = fabrica.crearVehiculo();
        Embalaje embalaje = fabrica.crearEmbalaje();
        salida.patron("Abstract Factory", "Servicio premium: "
                + vehiculoPremium.descripcion() + " + " + embalaje.tipo());

        // Prototype. Clonamos una ruta base y le cambiamos lo que haga falta.
        PlantillaRuta base = new PlantillaRuta("Ruta base")
                .agregarParada(bodega)
                .agregarParada(cliente);
        PlantillaRuta copia = base.clonar();
        copia.renombrar("Ruta del dia");
        salida.patron("Prototype", "Original: " + base);
        salida.patron("Prototype", "Clon:     " + copia);

        salida.saltoLinea();
    }

    // ---------------------------------------------------------------------
    // PATRONES ESTRUCTURALES
    // ---------------------------------------------------------------------
    private void estructurales() {
        salida.seccion("Estructurales");

        Ubicacion bodega = entrada.bodegaCentral();
        Ubicacion cliente = entrada.casaCliente();
        String zona = entrada.zonaTarifa();

        // Adapter. Adaptamos la API de mapas externa a lo que nosotros usamos.
        ServicioDistancia distancia = new AdaptadorApiMapas(new ApiMapasExterna());

        // Proxy. Envolvemos el servicio de tarifas con una cache.
        ProxyTarifasCache tarifas = new ProxyTarifasCache(new ServicioTarifasReal());

        // Facade. Una sola llamada esconde la distancia del Adapter y la tarifa del Proxy.
        FachadaReservas reservas = new FachadaReservas(distancia, tarifas);
        double costo1 = reservas.cotizar(bodega, cliente, zona);
        double costo2 = reservas.cotizar(bodega, cliente, zona); // la segunda sale de la cache
        salida.patron("Facade", String.format("Cotizacion 1: %.2f | Cotizacion 2: %.2f",
                costo1, costo2));
        salida.patron("Proxy", "Consultas reales: " + tarifas.consultasReales()
                + " | Servidas desde cache: " + tarifas.consultasEnCache());

        // Bridge. El tipo de envio y el medio van por separado.
        EnvioNacional envio = new EnvioNacional(new TransporteAereo());
        salida.patron("Bridge", envio.entregar());

        // Composite. Una ruta hecha de tramos y de otras rutas.
        ComponenteRuta primeraMilla = new Tramo("Bodega", "Hub", 8.0);
        RutaCompuesta ultimaMilla = new RutaCompuesta("Ultima milla")
                .agregar(new Tramo("Hub", "Barrio", 5.0))
                .agregar(new Tramo("Barrio", "Cliente", 2.0));
        RutaCompuesta rutaTotal = new RutaCompuesta("Ruta total")
                .agregar(primeraMilla)
                .agregar(ultimaMilla);
        salida.patron("Composite", String.format("%s = %.1f km",
                rutaTotal.describir(), rutaTotal.distanciaKm()));

        // Decorator. Le vamos pegando extras al envio basico.
        ServicioEnvio servicio = new ConEntregaUrgente(new ConSeguro(new EnvioBasico(10.0)));
        salida.patron("Decorator", String.format("%s = %.2f",
                servicio.descripcion(), servicio.costo()));

        // Flyweight. Muchas unidades comparten el mismo objeto modelo.
        FabricaModelos modelos = new FabricaModelos();
        ModeloVehiculo sprinter = modelos.obtener("Mercedes", "Sprinter", 0.12);
        UnidadFlota u1 = new UnidadFlota("AB-123", sprinter);
        UnidadFlota u2 = new UnidadFlota("CD-456",
                modelos.obtener("Mercedes", "Sprinter", 0.12));
        salida.patron("Flyweight", u1.descripcion() + " y " + u2.descripcion());
        salida.patron("Flyweight", "Modelos distintos creados en memoria: "
                + modelos.modelosCreados());

        salida.saltoLinea();
    }

    // ---------------------------------------------------------------------
    // PATRONES DE COMPORTAMIENTO
    // ---------------------------------------------------------------------
    private void comportamiento() {
        salida.seccion("Comportamiento");

        Ubicacion bodega = entrada.bodegaCentral();
        Ubicacion cliente = entrada.casaCliente();

        // Chain of Responsibility. La orden pasa por una cadena de validadores.
        OrdenTransporte orden = new OrdenTransporte.Builder(entrada.nombreCliente(), bodega, cliente)
                .conPeso(entrada.pesoPaqueteKg())
                .construir();
        ValidadorOrden validador = new ValidadorPeso();
        validador.encadenar(new ValidadorDestino());
        String error = validador.validar(orden);
        salida.patron("Chain of Responsibility",
                "Validacion: " + (error == null ? "OK" : "ERROR -> " + error));

        // Strategy. Elegimos como calcular la tarifa en el momento.
        for (EstrategiaTarifa estrategia : List.of(new TarifaPorDistancia(), new TarifaPorPeso())) {
            double precio = estrategia.calcular(entrada.distanciaEjemploKm(), entrada.pesoPaqueteKg());
            salida.patron("Strategy",
                    String.format("Tarifa %s = %.2f", estrategia.nombre(), precio));
        }

        // Aqui conviven cuatro patrones sobre un mismo paquete.
        // Observer, State, Memento y Command.
        Paquete paquete = new Paquete(entrada.numeroEnvio());
        paquete.suscribir(new NotificadorCliente("SMS", salida.canal("Observer")));
        paquete.suscribir(new NotificadorCliente("Email", salida.canal("Observer")));

        PanelOperaciones panel = new PanelOperaciones();
        salida.patron("State", "Estado inicial: " + paquete.estadoActual());
        panel.ejecutar(new AvanzarEnvioComando(paquete)); // pasa a EN_RUTA
        panel.ejecutar(new AvanzarEnvioComando(paquete)); // pasa a ENTREGADO
        salida.patron("State", "Estado final: " + paquete.estadoActual());
        panel.deshacerUltimo(); // deshacemos usando Command y Memento
        salida.patron("Command", "Deshacer ultima operacion (Command + Memento)");
        salida.patron("State", "Tras deshacer: " + paquete.estadoActual());

        // Iterator. Recorremos la flota sin saber como esta guardada por dentro.
        Flota flota = new Flota();
        entrada.unidadesFlota().forEach(flota::agregar);
        StringBuilder listado = new StringBuilder();
        for (String unidad : flota) {
            listado.append(" [").append(unidad).append("]");
        }
        salida.patron("Iterator", "Flota:" + listado);

        // Mediator. Los conductores se hablan a traves del centro, no entre ellos.
        CentroDespachoRadio central = new CentroDespachoRadio();
        List<String> nombres = entrada.nombresConductores();
        Conductor emisor = new Conductor(nombres.get(0), central);
        for (int i = 1; i < nombres.size(); i++) {
            new Conductor(nombres.get(i), central);
        }
        emisor.transmitir(entrada.mensajeRadio());
        salida.patron("Mediator", emisor.getNombre() + " transmite: \""
                + entrada.mensajeRadio() + "\"");
        for (Conductor conductor : central.conductores()) {
            if (conductor != emisor) {
                salida.patron("Mediator", conductor.getNombre() + " recibio: "
                        + conductor.mensajesRecibidos());
            }
        }

        // Template Method. Los pasos de la entrega van en un orden fijo.
        mostrarEntrega("Express", new EntregaExpress());
        mostrarEntrega("Economica", new EntregaEconomica());

        // Visitor. Un visitante de facturacion recorre envios de distinto tipo.
        VisitanteFacturacion facturacion = new VisitanteFacturacion();
        List<ElementoFacturable> facturables = List.of(
                new EnvioLocal(15.0),
                new EnvioInternacional(1200.0, 50.0));
        double total = 0;
        for (ElementoFacturable elemento : facturables) {
            total += elemento.aceptar(facturacion);
        }
        salida.patron("Visitor", String.format("Facturacion total: %.2f", total));

        // Interpreter. Armamos una regla de recargo con un mini lenguaje y la
        // evaluamos contra los datos del envio.
        ExpresionReglaEnvio reglaRecargo = new ReglaY(new ReglaUrgente(), new ReglaFragil());
        ContextoEnvio contextoEnvio = new ContextoEnvio(
                entrada.paqueteUrgente(), entrada.paqueteFragil());
        boolean aplicaRecargo = reglaRecargo.interpretar(contextoEnvio);
        salida.patron("Interpreter", "Regla " + reglaRecargo.texto()
                + " -> " + (aplicaRecargo ? "aplica recargo" : "sin recargo"));

        salida.saltoLinea();
    }

    private void mostrarEntrega(String tipo, ProcesoEntrega proceso) {
        salida.patron("Template Method", "Entrega " + tipo + ":");
        for (String paso : proceso.procesar()) {
            salida.detalle(paso);
        }
    }
}
