# Guion de exposicion - TransExpress

Guion para exponer el proyecto. La idea es contar una sola historia, el viaje
de un paquete, y colgar cada patron de un momento de esa historia, para que no
parezcan 23 temas sueltos sino un sistema donde cada pieza tiene un porque.

Tiempo estimado: 8 a 10 minutos de exposicion, mas preguntas.

Como usar este documento:
- Las secciones 1 a 5 son el guion de la exposicion completa.
- La seccion 6 es el guion hablado del trio que suele preguntar el profesor
  (State, Observer, Memento), para soltarlo de memoria.
- La seccion 7 es un banco de preguntas y respuestas para defenderte.

---

## 1. El problema y la idea (30 s)

TransExpress es una empresa de transporte. El reto era meter los 23 patrones
GoF en un mismo sistema que funcione de verdad, no 23 ejemplos sueltos. La
clave es que los patrones conviven y se apoyan entre si a lo largo del ciclo de
vida de un envio.

Nota sobre el conteo: el catalogo de Refactoring Guru agrupa 22 patrones porque
no incluye Interpreter. Nosotros lo agregamos, asi que el proyecto cubre los 23
patrones clasicos de la Gang of Four. Si el profesor pregunta por que 23 y no
22, esa es la respuesta.

---

## 2. La arquitectura en una frase (1 min)

Separamos responsabilidades en 4 clases:

- Main solo arranca el programa.
- Cliente tiene la logica central y orquesta los patrones.
- Entrada da los datos.
- Salida los muestra.

Regla de oro: ningun patron imprime ni lee por su cuenta. Todos devuelven
datos y solo el Cliente habla con Entrada y Salida. Esto es responsabilidad
unica de SOLID, y es lo que permite que el sistema sea ordenado aun con 23
patrones dentro.

Dibujo para el tablero o slide:

```
          Entrada (datos)
             |
             v
Main  ->  Cliente  ->  (los 23 patrones)
             |
             v
          Salida (mostrar)
```

---

## 3. El recorrido del paquete (nucleo, 5 a 6 min)

Expongo en el mismo orden que la ejecucion y voy usando la salida de consola
como hilo conductor. Una frase por patron. La consola ya viene rotulada con
[Singleton], [Builder], etc., asi que sirve de indice visual.

### Creacionales (crean los objetos del dominio)

| Momento del negocio | Patron | Frase de una linea |
|---|---|---|
| Config unica de la empresa | Singleton | una sola instancia compartida e inmutable |
| Armar la orden paso a paso | Builder | evita el constructor con muchos parametros |
| Asignar vehiculo | Factory Method | la subclase decide que vehiculo crea |
| Servicio premium coherente | Abstract Factory | crea familias que combinan vehiculo y embalaje |
| Clonar una ruta base | Prototype | copio en vez de construir desde cero |

### Estructurales (ensamblan esos objetos en estructuras mas grandes)

| Momento del negocio | Patron | Frase de una linea |
|---|---|---|
| Cotizar envio | Facade | una sola llamada esconde el subsistema |
| que usa mapas externos | Adapter | traduzco una API externa a mi interfaz |
| y tarifas con cache | Proxy | no repito la consulta cara |
| Tipo de envio vs medio | Bridge | nacional y aereo varian por separado |
| Ruta de tramos y sub-rutas | Composite | trato igual un tramo y una ruta entera |
| Extras al envio | Decorator | apilo seguro mas urgencia sobre el basico |
| Muchas unidades, un modelo | Flyweight | comparto el modelo para ahorrar memoria |

### Comportamiento (reparten responsabilidades y algoritmos)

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
| Regla de recargo | Interpreter | un mini lenguaje, URGENTE Y FRAGIL, que se evalua |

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

Frase de cierre: no son 23 patrones puestos a la fuerza, cada uno resuelve un
problema real del negocio y varios colaboran sobre el mismo objeto.

---

## 6. Guion hablado del trio estrella: State, Observer y Memento

Si el profesor pide profundizar, este es el trio que vive junto en la clase
Paquete. Cuentalo en este orden, que es el orden en que pasan las cosas.

### State: el estado que sabe comportarse

Un envio pasa por CREADO, EN_RUTA y ENTREGADO. Lo facil seria un String y un
monton de if. En vez de eso, cada estado es un objeto que sabe dos cosas: como
se llama y cual es el estado que le sigue.

- La interfaz EstadoEnvio pide: siguiente(), nombre() y esFinal().
- EstadoCreado.siguiente() devuelve EstadoEnRuta. O sea, cada estado conoce a
  su sucesor.
- El Paquete no decide nada: cuando avanza, le pregunta al estado actual quien
  sigue. EstadoEntregado se devuelve a si mismo, por eso es el final.

Frase para rematar: la transicion vive en los estados, no en un if gigante.
Agregar un estado nuevo es crear una clase, sin tocar el Paquete.

### Observer: el que avisa sin saber a quien

Cuando el paquete cambia de estado, hay que avisarle al cliente por SMS y
Email. Lo malo seria que el paquete conociera a cada notificador por su nombre.

- El Paquete es el sujeto observable: guarda una lista de observadores y, al
  cambiar, los recorre y les avisa con notificar().
- NotificadorCliente es el observador concreto. Hay uno para SMS y otro para
  Email. Cada uno reacciona al aviso a su manera.
- Por eso en la consola se ve el aviso doble, SMS y Email, cada vez que el
  paquete avanza.

Frase para rematar: el paquete no sabe quien lo escucha ni cuantos son. Puedo
agregar WhatsApp manana sin tocarlo.

Detalle que suma puntos: el notificador no imprime por su cuenta. Recibe a
donde mandar el mensaje como un Consumer inyectado, asi la capa de Salida sigue
siendo la unica que escribe en consola.

### Memento: la foto para poder deshacer

Para deshacer un avance hay que haber guardado como estaba antes, pero sin
exponer las tripas del paquete.

- Antes de avanzar, el Paquete crea un MementoPaquete con guardar(). Es una
  foto del estado actual.
- Para deshacer, restaurar() vuelve a poner ese estado.
- El truco elegante: en MementoPaquete el metodo getEstado() no es public, es
  de paquete. Como Paquete y MementoPaquete viven en el mismo paquete, solo el
  Paquete puede abrir la foto. Nadie mas.

Frase para rematar: el memento es una caja sellada. Guarda el estado pero solo
el originador puede leerlo. Esa es la forma correcta de hacer Memento en Java
sin romper el encapsulamiento.

### Como bailan los tres juntos

1. El paquete arranca en CREADO (State).
2. avanzar(): el estado dice que sigue EN_RUTA (State) y avisa a SMS y Email
   (Observer).
3. avanzar() otra vez: llega a ENTREGADO (State) y vuelve a notificar
   (Observer).
4. Deshacer: antes de cada avance se guardo una foto (Memento). Se restaura y
   el paquete vuelve a EN_RUTA.

En la consola se ve asi:

```
[State] Estado inicial: CREADO
[Observer] (SMS) Envio ENV-0001 ahora esta: EN_RUTA
[Observer] (Email) Envio ENV-0001 ahora esta: EN_RUTA
[Observer] (SMS) Envio ENV-0001 ahora esta: ENTREGADO
[Observer] (Email) Envio ENV-0001 ahora esta: ENTREGADO
[State] Estado final: ENTREGADO
[Command] Deshacer ultima operacion (Command + Memento)
[State] Tras deshacer: EN_RUTA
```

Cierre del trio: un solo objeto, el Paquete, es sujeto observable (Observer),
delega su ciclo de vida en objetos de estado (State) y se deja fotografiar para
deshacer (Memento). Los tres colaboran sobre el mismo objeto sin pisarse. Quien
dispara el deshacer es el patron Command, el cuarto invitado a esa fiesta.

---

## 7. Banco de preguntas tipicas y como responder

Preguntas que suele hacer un profesor y una respuesta corta y segura.

- Por que no usaste un enum para el estado?
  Un enum funciona para guardar el nombre, pero con State cada estado ademas
  sabe cual es su sucesor y encapsula su propio comportamiento. Si manana un
  estado necesita logica propia, se agrega en su clase sin tocar a los demas.

- Cual es la diferencia entre Memento y simplemente copiar el objeto?
  Memento no solo copia, controla quien puede leer la copia. La foto se expone
  solo al originador, asi no se rompe el encapsulamiento. Una copia publica
  cualquiera la podria manipular.

- Diferencia entre Factory Method y Abstract Factory?
  Factory Method crea un solo producto y la subclase decide cual. Abstract
  Factory crea una familia de productos que combinan entre si, por ejemplo
  vehiculo mas embalaje, y garantiza que la familia sea coherente.

- Decorator y herencia no son lo mismo?
  No. Con herencia tendria que crear una clase por cada combinacion, por
  ejemplo EnvioConSeguroYUrgente. Con Decorator apilo capas en tiempo de
  ejecucion y las combino libremente, sin explosion de subclases.

- Proxy y Decorator se parecen, en que se diferencian?
  Los dos envuelven a otro objeto con la misma interfaz. Decorator agrega
  comportamiento nuevo, mas costo, mas texto. Proxy controla el acceso, en
  nuestro caso cachea para no repetir la consulta cara, pero no cambia el
  resultado.

- Que principios SOLID se ven mas claros?
  Responsabilidad unica en la separacion Main, Cliente, Entrada, Salida. Y
  abierto cerrado en Strategy y en Chain of Responsibility: agrego una
  estrategia o un validador sin tocar el codigo que los usa.

- Por que ningun patron imprime?
  Para no mezclar logica con presentacion. Si manana la salida va a un archivo
  o a una interfaz grafica, solo cambia la clase Salida. Ningun patron se
  entera.

- Que pasa si quiero un canal nuevo de notificacion?
  Creo otro NotificadorCliente con ese canal y lo suscribo al paquete. No toco
  ni el paquete ni los otros notificadores. Eso es Observer bien hecho.

---

## Como ejecutar en vivo

```bash
mvn compile
mvn exec:java
```

Consejo: tener la consola ya ejecutada antes de empezar, o mostrar la Figura 2
del informe, e ir senalando linea por linea mientras cuentas cada patron.
