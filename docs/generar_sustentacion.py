#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
Genera el informe de sustentacion final de TransExpress en formato .docx,
enfocado en la ventana grafica y como transcurre.

Reutiliza los datos de portada (autores, materia, logo) de contenido_informe.py
pero con un titulo propio y contenido propio. El codigo de las clases se lee en
vivo de los .java, de modo que el informe siempre refleja el codigo vigente.

Espacios reservados para imagenes:
  - Capturas de la ventana (Figuras): el equipo las inserta manualmente.

Uso:
    PYTHONPATH=/projects/sandbox/.pylibs python3 docs/generar_sustentacion.py
"""

import os
from docx import Document
from docx.shared import Pt, RGBColor, Inches
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.oxml.ns import qn
from docx.oxml import OxmlElement

import contenido_informe as C

RAIZ = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SRC = os.path.join(RAIZ, "src", "main", "java", "com", "transporte")

AZUL = RGBColor(0x1F, 0x4E, 0x79)
GRIS = RGBColor(0x59, 0x59, 0x59)
FONDO_CODIGO = "F2F2F2"

TITULO = "Sustentación Proyecto Final - TransExpress"
SUBTITULO = "Interfaz gráfica del ciclo de estado de un envío"

# Clases nuevas que documenta este informe (ruta relativa a src/.../transporte).
CLASES_VENTANA = [
    ("Main.java", "Main.java"),
    ("SalidaGrafica.java", "app/SalidaGrafica.java"),
    ("VentanaEstado.java", "app/VentanaEstado.java"),
]


# ---------------------------------------------------------------------------
# Utilidades
# ---------------------------------------------------------------------------
def leer_codigo(ruta_relativa):
    ruta = os.path.join(SRC, ruta_relativa)
    with open(ruta, "r", encoding="utf-8") as f:
        return f.read().rstrip("\n")


def sombrear(parrafo, color_hex):
    ppr = parrafo._p.get_or_add_pPr()
    shd = OxmlElement("w:shd")
    shd.set(qn("w:val"), "clear")
    shd.set(qn("w:color"), "auto")
    shd.set(qn("w:fill"), color_hex)
    ppr.append(shd)


def bloque_codigo(doc, codigo):
    p = doc.add_paragraph()
    p.paragraph_format.left_indent = Pt(6)
    p.paragraph_format.space_before = Pt(4)
    p.paragraph_format.space_after = Pt(4)
    sombrear(p, FONDO_CODIGO)
    run = p.add_run(codigo)
    run.font.name = "Consolas"
    run.font.size = Pt(8.5)


def parrafo_italico_gris(doc, texto, centrado=False):
    p = doc.add_paragraph()
    if centrado:
        p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = p.add_run(texto)
    r.italic = True
    r.font.color.rgb = GRIS
    return p


def marcador_imagen(doc, texto):
    p = doc.add_paragraph()
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = p.add_run(texto)
    r.italic = True
    r.font.color.rgb = GRIS


# ---------------------------------------------------------------------------
# Secciones
# ---------------------------------------------------------------------------
def agregar_portada(doc):
    p = doc.add_paragraph()
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = p.add_run(C.PORTADA["universidad_linea1"])
    r.font.size = Pt(13)
    r.font.color.rgb = GRIS

    logo = None
    for nombre in ("logo_universidad.png", "logo_universidad.jpg",
                   "logo_universidad.jpeg"):
        ruta = os.path.join(RAIZ, "docs", nombre)
        if os.path.exists(ruta):
            logo = ruta
            break
    if logo:
        p = doc.add_paragraph()
        p.alignment = WD_ALIGN_PARAGRAPH.CENTER
        p.add_run().add_picture(logo, width=Inches(2.2))
    else:
        marcador_imagen(doc, "[ Espacio reservado para el logo de la universidad ]")

    doc.add_paragraph()
    p = doc.add_paragraph()
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = p.add_run(C.PORTADA["materia"])
    r.font.size = Pt(14)
    r.bold = True
    r.font.color.rgb = AZUL

    doc.add_paragraph()
    p = doc.add_paragraph()
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = p.add_run(TITULO)
    r.font.size = Pt(24)
    r.bold = True
    r.font.color.rgb = AZUL

    p = doc.add_paragraph()
    p.alignment = WD_ALIGN_PARAGRAPH.CENTER
    r = p.add_run(SUBTITULO)
    r.font.size = Pt(13)
    r.italic = True
    r.font.color.rgb = GRIS

    for _ in range(3):
        doc.add_paragraph()

    for i, autor in enumerate(C.PORTADA["autores"]):
        if i > 0:
            doc.add_paragraph()
        for linea, size in [
            (autor["nombre"], 13),
            (autor["codigo"], 12),
            (autor["correo"], 12),
        ]:
            p = doc.add_paragraph()
            p.alignment = WD_ALIGN_PARAGRAPH.CENTER
            r = p.add_run(linea)
            r.font.size = Pt(size)

    doc.add_page_break()


def agregar_tabla_contenido(doc):
    doc.add_heading("Tabla de contenido", level=1)
    for e in [
        "1. Introducción",
        "2. La ventana en pantalla",
        "3. Cómo transcurre la ventana",
        "4. Los patrones que entran en juego",
        "5. Código de las clases",
    ]:
        doc.add_paragraph(e)
    doc.add_page_break()


def agregar_introduccion(doc):
    doc.add_heading("1. Introducción", level=1)
    for parrafo in [
        "Esta sustentación final toma el proyecto TransExpress, donde los 23 "
        "patrones de diseño de la Gang of Four conviven en una misma "
        "aplicación, y le agrega una ventana gráfica sencilla para mostrar en "
        "vivo el ciclo de estado de un envío. El objetivo es que el jurado vea "
        "los patrones de comportamiento funcionando, no solo en la salida por "
        "consola, sino con botones que se pueden pulsar.",

        "La ventana sigue la misma arquitectura por capas del proyecto. Main "
        "solo ensambla las piezas y arranca; la lógica de los patrones vive en "
        "las clases de dominio; y la presentación gráfica se encapsula en una "
        "capa aparte llamada SalidaGrafica, el equivalente visual de la clase "
        "Salida que escribe por consola. Así, ninguna clase de patrón sabe que "
        "existe una ventana.",

        "En una sola pantalla se evidencian cuatro patrones de comportamiento "
        "colaborando sobre un mismo objeto, el paquete: State modela el ciclo "
        "de vida, Command encapsula cada acción de los botones, Memento guarda "
        "una foto para poder deshacer y Observer mantiene la pantalla "
        "sincronizada con el estado real del paquete.",
    ]:
        doc.add_paragraph(parrafo)
    doc.add_page_break()


def agregar_vista(doc):
    doc.add_heading("2. La ventana en pantalla", level=1)
    doc.add_paragraph(
        "La ventana muestra, en grande, el estado actual del envío (CREADO, "
        "EN_RUTA o ENTREGADO) y una línea de registro con la última acción "
        "realizada. Debajo tiene dos botones: Retroceder y Avanzar. El botón "
        "Avanzar se deshabilita solo cuando el envío llega al estado final "
        "ENTREGADO, porque ya no hay a dónde avanzar."
    )
    marcador_imagen(doc, "[ Espacio reservado para la captura de la ventana (estado inicial) ]")
    parrafo_italico_gris(
        doc, "Figura 1. Ventana al abrir, con el envío en su estado inicial.",
        centrado=True)
    doc.add_page_break()


def agregar_flujo(doc):
    doc.add_heading("3. Cómo transcurre la ventana", level=1)

    doc.add_paragraph(
        "El recorrido típico durante la sustentación es el siguiente. Cada "
        "paso describe qué hace el usuario y qué ocurre por dentro."
    )

    pasos = [
        ("Al abrir la ventana",
         "Main crea un paquete y se lo entrega a SalidaGrafica, que abre la "
         "ventana en el hilo de eventos de Swing. La ventana se suscribe como "
         "observadora del paquete y muestra el estado inicial, CREADO."),
        ("Primer clic en Avanzar",
         "La ventana crea un comando AvanzarEnvioComando y se lo pasa a su "
         "PanelOperaciones, que lo ejecuta y lo guarda en el historial. El "
         "comando, antes de avanzar, le pide al paquete una foto de su estado "
         "(Memento). El paquete avanza a EN_RUTA y notifica a la ventana "
         "(Observer), que refresca la etiqueta."),
        ("Segundo clic en Avanzar",
         "Se repite el proceso: el paquete pasa a ENTREGADO y la ventana se "
         "actualiza. Como ENTREGADO es el estado final, el botón Avanzar queda "
         "deshabilitado."),
        ("Clic en Retroceder",
         "El PanelOperaciones saca el último comando del historial y llama a su "
         "método deshacer. El comando restaura la foto que había guardado "
         "(Memento), de modo que el paquete vuelve al estado anterior, de "
         "ENTREGADO a EN_RUTA. La ventana vuelve a quedar habilitada para "
         "avanzar."),
        ("Más clics en Retroceder",
         "Cada clic deshace un comando más, hasta volver al estado inicial "
         "CREADO. Si ya no quedan comandos en el historial, Retroceder no hace "
         "nada."),
    ]
    for titulo, texto in pasos:
        p = doc.add_paragraph()
        p.add_run(titulo + ". ").bold = True
        p.add_run(texto)

    marcador_imagen(doc, "[ Espacio reservado para la captura de la ventana (estado EN_RUTA o ENTREGADO) ]")
    parrafo_italico_gris(
        doc, "Figura 2. Ventana tras avanzar el estado del envío.",
        centrado=True)
    doc.add_page_break()


def agregar_patrones(doc):
    doc.add_heading("4. Los patrones que entran en juego", level=1)
    doc.add_paragraph(
        "La ventana no reimplementa ningún patrón: reutiliza las clases que ya "
        "existían en el proyecto. Estos son los cuatro que se evidencian al "
        "usarla."
    )
    items = [
        ("State",
         "El paquete delega su ciclo de vida en objetos de estado (CREADO, "
         "EN_RUTA, ENTREGADO). Cada estado sabe cuál es el siguiente, así que "
         "la ventana nunca decide la transición; solo pide avanzar y muestra el "
         "resultado."),
        ("Command",
         "Cada clic en Avanzar se convierte en un objeto AvanzarEnvioComando. "
         "El PanelOperaciones ejecuta el comando y lo guarda en un historial, "
         "lo que hace posible el botón Retroceder sin que la ventana sepa qué "
         "hace el comando por dentro."),
        ("Memento",
         "Antes de avanzar, el comando guarda una foto del estado del paquete. "
         "Al retroceder, restaura esa foto. La foto es una caja sellada: solo "
         "el paquete puede leerla, así no se rompe el encapsulamiento."),
        ("Observer",
         "La ventana se suscribe al paquete. Cuando el paquete avanza, avisa a "
         "sus observadores y la ventana refresca la etiqueta sola, sin que "
         "nadie la llame a mano. Si se quisiera otra vista del mismo envío, "
         "bastaría con suscribir otro observador."),
    ]
    for nombre, texto in items:
        p = doc.add_paragraph()
        p.add_run(nombre + ". ").bold = True
        p.add_run(texto)

    doc.add_paragraph(
        "Un detalle honesto para la sustentación: el avance del paquete "
        "notifica por Observer, pero el deshacer no dispara esa notificación, "
        "para no alterar la salida por consola del resto del proyecto. Por eso "
        "la ventana, al retroceder, refresca la pantalla leyendo directamente "
        "el estado actual del paquete."
    )
    doc.add_page_break()


def agregar_codigo(doc):
    doc.add_heading("5. Código de las clases", level=1)
    doc.add_paragraph(
        "Se muestran las clases propias de la interfaz. Siguiendo el pedido de "
        "la sustentación, quedan sin comentarios: solo la lógica."
    )
    for nombre, archivo in CLASES_VENTANA:
        sub = doc.add_paragraph()
        r = sub.add_run(nombre)
        r.bold = True
        r.font.color.rgb = AZUL
        bloque_codigo(doc, leer_codigo(archivo))


# ---------------------------------------------------------------------------
# Main
# ---------------------------------------------------------------------------
def main():
    doc = Document()
    agregar_portada(doc)
    agregar_tabla_contenido(doc)
    agregar_introduccion(doc)
    agregar_vista(doc)
    agregar_flujo(doc)
    agregar_patrones(doc)
    agregar_codigo(doc)

    salida = os.path.join(RAIZ, "docs", "Sustentacion_TransExpress.docx")
    doc.save(salida)
    print("Informe de sustentacion generado:", salida)
    print("Clases documentadas:", len(CLASES_VENTANA))


if __name__ == "__main__":
    main()
