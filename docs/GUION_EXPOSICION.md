# Guion de exposicion - TransExpress

Guion para exponer el proyecto. La idea es contar una sola historia (el viaje
de un paquete) y colgar cada patron de un momento de esa historia, para que no
parezcan 22 temas sueltos sino un sistema donde cada pieza tiene un porque.

Tiempo estimado: 8 a 10 minutos.

---

## 1. El problema y la idea (30 s)

TransExpress es una empresa de transporte. El reto era meter los 22 patrones
GoF en un mismo sistema que funcione de verdad, no 22 ejemplos sueltos. La
clave es que los patrones conviven y se apoyan entre si a lo largo del ciclo de
vida de un envio.

---

## 2. La arquitectura en una frase (1 min)

Separamos responsabilidades en 4 clases:

- Main solo arranca el programa.
- Cliente tiene la logica central y orquesta los patrones.
- Entrada da los datos.
- Salida los muestra.

Regla de oro: ningun patron imprime ni lee por su cuenta. Todos devuelven
datos y solo el Cliente habla con Entrada y Salida.

Dibujo para el tablero o slide:

```
Main  ->  Cliente  ->  (los 22 patrones)
               ^  Entrada (datos)
               v  Salida (mostrar)
```

---

## 3. El recorrido del paquete (nucleo, 5 a 6 min)

Expongo en el mismo orden que la ejecucion y voy usando la salida de consola
como hilo conductor. Una frase por patron.

### Creacionales

| Momento del negocio | Patron | Frase de una linea |
|---|---|---|
| Config unica de la empresa | Singleton | una sola instancia compartida |
| Armar la orden paso a paso | Builder | evita el constructor con muchos parametros |
| Asignar vehiculo | Factory Method | la subclase decide que vehiculo crea |
| Servicio premium coherente | Abstract Factory | crea familias que combinan vehiculo y embalaje |
| Clonar una ruta base | Prototype | copio en vez de construir desde cero |

### Estructurales

| Momento del negocio | Patron | Frase de una linea |
|---|---|---|
| Cotizar envio | Facade | una sola llamada esconde el subsistema |
| que usa mapas externos | Adapter | traduzco una API externa a mi interfaz |
| y tarifas con cache | Proxy | no repito la consulta cara |
| Tipo de envio vs medio | Bridge | nacional y aereo varian por separado |
| Ruta de tramos y sub-rutas | Composite | trato igual un tramo y una ruta entera |
| Extras al envio | Decorator | apilo seguro mas urgencia sobre el basico |
| Muchas unidades, un modelo | Flyweight | comparto el modelo para ahorrar memoria |

### Comportamiento

| Momento del negocio | Patron | Frase de una linea |
|---|---|---|
| Validar la orden | Chain of Responsibility | cada validador delega al siguiente |
| Elegir tarifa | Strategy | cambio el algoritmo en tiempo de ejecucion |
| Ciclo de vida del envio | State | CREADO, EN_RUTA, ENTREGADO, sin ifs gigantes |
| Avisar al cliente | Observer | SMS y Email se enteran del cambio |
| Avanzar y deshacer | Command y Memento | cada avance guarda una foto para deshacer |
| Recorrer la flota | Iterator | for-each sin exponer la estructura |
| Coordinar conductores | Mediator | no se conocen entre si, solo al centro |
| Proceso de entrega | Template Method | pasos fijos, detalles variables |
| Facturar | Visitor | agrego operaciones sin tocar las clases |

---

## 4. El momento estrella: la convivencia (1 a 2 min)

Aqui esta lo que diferencia al proyecto. Un mismo objeto reune varios patrones.

- La clase Paquete es State, Observer, Memento y Command a la vez: cambia de
  estado, notifica al cliente en cada transicion, y cada avance se puede
  deshacer restaurando una foto del estado anterior.
- FachadaReservas usa por dentro Adapter (distancia) y Proxy (tarifas).

Mostrarlo en la salida de consola: el paquete pasa a ENTREGADO, notifica por
SMS y Email, y luego vuelve a EN_RUTA al deshacer. Ese es el momento wow.

---

## 5. Cierre (30 s): principios

Todo respeta SOLID y evita antipatrones:

- State en vez de cadenas de condicionales.
- Singleton inmutable, no una variable global.
- Builder en vez de constructor telescopico.
- Composite en su variante segura.
- Flyweight inmutable.

---

## Consejos para que se vea uniforme

1. Misma plantilla para cada patron: que resuelve, donde esta en TransExpress,
   que clases, que linea de la consola. Repetir ese molde da sensacion de orden.
2. Ejecutar el programa en vivo (o mostrar la Figura 2 del informe) e ir
   senalando linea por linea. La salida ya viene rotulada con [Singleton],
   [Builder], etc., asi que la consola es el indice visual.

## Como ejecutar en vivo

```bash
mvn compile
mvn exec:java
```
