# El diseño de la ventana está en ventana.ui 
# aquí solo se carga ese diseño y se programa lo que hace cada elemento.
from PySide6.QtWidgets import QMessageBox, QFileDialog
from PySide6.QtUiTools import QUiLoader
from PySide6.QtCore import QDate
from datos import cargar_peliculas, guardar_peliculas
from Pelicula import Pelicula

# Constantes
FORMATO_FECHA = "yyyy-MM-dd"
NOMBRE_FICHERO = "peliculas.json"
NOMBRE_DISENO = "ventana.ui"

# Clase que representa la ventana principal de la aplicación
class VentanaPrincipal:

    # Constructor
    def __init__(self):
        # Carga el diseño de la ventana desde el archivo .ui
        cargador = QUiLoader()
        self.ventana = cargador.load(NOMBRE_DISENO)

        # Fichero JSON que se está usando 
        self.ruta_fichero = NOMBRE_FICHERO

        # Lista de películas cada película es un objeto de la clase Pelicula
        self.peliculas = cargar_peliculas(self.ruta_fichero)

        # Posición real en self.peliculas de cada película que se ve en la lista
        # (con un filtro puesto no coincide con la fila de la pantalla)
        self.posiciones_mostradas = []

        # Posición de la película que se está editando -1 = película nueva
        self.indice_editando = -1

        # La fecha por defecto es hoy
        self.ventana.campo_fecha.setDate(QDate.currentDate())
        self.ventana.statusbar.showMessage("Lista cargada de " + self.ruta_fichero)

        self.conectar_eventos()
        self.refrescar_lista()

    # Muestra la ventana
    def mostrar(self):
        self.ventana.show()

    #Eventos
    # Conecta cada elemento con la función que responde
    def conectar_eventos(self):
        
        self.ventana.accion_abrir.triggered.connect(self.abrir_lista)
        self.ventana.accion_guardar_como.triggered.connect(self.guardar_lista_como)
        self.ventana.accion_salir.triggered.connect(self.ventana.close)

        self.ventana.combo_filtro.currentIndexChanged.connect(self.refrescar_lista)
        self.ventana.check_ocultar_vistas.stateChanged.connect(self.refrescar_lista)
        self.ventana.lista.itemSelectionChanged.connect(self.seleccionar_pelicula)
        self.ventana.slider_ganas.valueChanged.connect(self.cambiar_ganas)

        self.ventana.boton_nueva.clicked.connect(self.limpiar_formulario)
        self.ventana.boton_limpiar.clicked.connect(self.limpiar_formulario)
        self.ventana.boton_guardar.clicked.connect(self.guardar_pelicula)
        self.ventana.boton_eliminar.clicked.connect(self.eliminar_pelicula)

    # Cuando se mueve el slider se actualiza el número que hay al lado
    def cambiar_ganas(self, valor):
        self.ventana.label_ganas.setText(str(valor))

    # Cuando se selecciona una película de la lista, sus datos pasan al formulario
    def seleccionar_pelicula(self):
        elementos = self.ventana.lista.selectedItems()
        # Solo hacemos algo si hay alguna película seleccionada
        if len(elementos) > 0:
            # Miramos en qué fila de la lista está la película seleccionada
            fila = self.ventana.lista.row(elementos[0])
            self.mostrar_en_formulario(fila)

    # Pasa los datos de la película seleccionada al formulario
    def mostrar_en_formulario(self, fila):
        # Con la fila buscamos la posición real que tiene la película en self.peliculas
        self.indice_editando = self.posiciones_mostradas[fila]
        pelicula = self.peliculas[self.indice_editando]

        self.ventana.campo_titulo.setText(pelicula.titulo)
        self.ventana.combo_genero.setCurrentText(pelicula.genero)
        self.ventana.campo_fecha.setDate(QDate.fromString(pelicula.fecha, FORMATO_FECHA))
        self.ventana.slider_ganas.setValue(pelicula.ganas)
        self.ventana.check_vista.setChecked(pelicula.vista)
        self.ventana.campo_notas.setPlainText(pelicula.notas)
        self.ventana.statusbar.showMessage("Editando: " + pelicula.titulo)

    # Comprueba que haya título y guarda la película
    def guardar_pelicula(self):
        titulo = self.ventana.campo_titulo.text().strip()
        # Si no hay título, muestra un mensaje de advertencia y no guarda
        if titulo == "":
            QMessageBox.warning(self.ventana, "Falta el título", "Escribe el título de la película.")
        else:
            self.guardar_datos_formulario(titulo)

    # Crea una película nueva o actualiza la que se está editando
    def guardar_datos_formulario(self, titulo):
        # Creamos un objeto Pelicula con los datos del formulario
        pelicula = Pelicula(
            titulo,
            self.ventana.combo_genero.currentText(),
            self.ventana.campo_fecha.date().toString(FORMATO_FECHA),
            self.ventana.slider_ganas.value(),
            self.ventana.check_vista.isChecked(),
            self.ventana.campo_notas.toPlainText()
        )

        # Si self.indice_editando es -1, es una película nueva, si no, es una edición
        if self.indice_editando == -1:
            self.peliculas.append(pelicula)
            mensaje = "Película añadida: " + titulo
        else:
            self.peliculas[self.indice_editando] = pelicula
            mensaje = "Película editada: " + titulo

        # Guardamos la lista en el fichero, limpiamos el formulario y refrescamos la lista
        self.guardar_en_fichero()
        self.limpiar_formulario()
        self.refrescar_lista()
        self.ventana.statusbar.showMessage(mensaje)

    # Elimina la película seleccionada
    def eliminar_pelicula(self):
        # Solo se puede eliminar si hay una película seleccionada
        if self.indice_editando == -1:
            QMessageBox.information(self.ventana, "Eliminar", "Selecciona primero una película de la lista.")
        else:
            self.confirmar_eliminar()

    # Pide confirmación y, si se responde que sí, elimina la película
    def confirmar_eliminar(self):
        # Pide confirmación para eliminar la película seleccionada
        titulo = self.peliculas[self.indice_editando].titulo
        respuesta = QMessageBox.question(self.ventana, "Eliminar", "¿Seguro que quieres eliminar " + titulo + "?")
        # Si se responde que sí, se elimina la película, se guarda el fichero y se refresca la lista
        if respuesta == QMessageBox.Yes:
            self.peliculas.pop(self.indice_editando)
            self.guardar_en_fichero()
            self.limpiar_formulario()
            self.refrescar_lista()
            self.ventana.statusbar.showMessage("Película eliminada: " + titulo)

    # Deja el formulario vacío y vuelve al modo "película nueva"
    def limpiar_formulario(self):
        self.indice_editando = -1
        self.ventana.lista.clearSelection()
        self.ventana.campo_titulo.clear()
        self.ventana.combo_genero.setCurrentIndex(0)
        self.ventana.campo_fecha.setDate(QDate.currentDate())
        self.ventana.slider_ganas.setValue(5)
        self.ventana.check_vista.setChecked(False)
        self.ventana.campo_notas.clear()
        self.ventana.campo_titulo.setFocus()

    #Lista
    # Vuelve a llenar la lista aplicando los filtros
    def refrescar_lista(self):
        self.ventana.lista.clear()
        self.posiciones_mostradas = []
        genero_filtro = self.ventana.combo_filtro.currentText()
        ocultar_vistas = self.ventana.check_ocultar_vistas.isChecked()
        mostradas = 0

        # Recorremos todas las películas y añadimos a la lista solo las que cumplen los filtros
        for posicion in range(len(self.peliculas)):
            pelicula = self.peliculas[posicion]

            # Miramos si la película cumple los filtros
            mostrar = True
            # Si el filtro de género no es "Todos" y la película no es del género seleccionado, no se muestra
            if genero_filtro != "Todos" and pelicula.genero != genero_filtro:
                mostrar = False

            # Si se ha marcado ocultar vistas y la película ya se ha visto, no se muestra
            if ocultar_vistas and pelicula.vista:
                mostrar = False

            # Si se cumple todo, se añade a la lista
            if mostrar:
                texto = pelicula.titulo + "  (" + pelicula.genero + ")  - ganas: " + str(pelicula.ganas)

                # Si la película ya se ha visto, se añade [VISTA] al principio del texto
                if pelicula.vista:
                    texto = "[VISTA] " + texto
                self.ventana.lista.addItem(texto)
                # Guardamos la posición real para saber cuál es al seleccionarla
                self.posiciones_mostradas.append(posicion)
                mostradas = mostradas + 1

        self.ventana.label_contador.setText("Mostrando " + str(mostradas) + " de " + str(len(self.peliculas)))

    # Ficheros
    # Guarda la lista en el fichero actual
    def guardar_en_fichero(self):
        guardar_peliculas(self.ruta_fichero, self.peliculas)

    # Abre otra lista desde un fichero JSON
    def abrir_lista(self):
        resultado = QFileDialog.getOpenFileName(self.ventana, "Abrir lista", "", "Ficheros JSON (*.json)")
        # El primer valor del resultado es el nombre del fichero elegido
        ruta = resultado[0]
        if ruta != "":
            self.ruta_fichero = ruta
            self.peliculas = cargar_peliculas(ruta)
            self.limpiar_formulario()
            self.refrescar_lista()
            self.ventana.statusbar.showMessage("Lista cargada de " + ruta)

    # Guarda la lista actual en otro fichero JSON y pasa a usar ese
    def guardar_lista_como(self):
        resultado = QFileDialog.getSaveFileName(self.ventana, "Guardar lista como", "", "Ficheros JSON (*.json)")
        # El primer valor del resultado es el nombre del fichero elegido
        ruta = resultado[0]
        # Si se ha elegido un fichero, se guarda la lista en ese fichero y se pasa a usarlo
        if ruta != "":
            self.ruta_fichero = ruta
            self.guardar_en_fichero()
            self.ventana.statusbar.showMessage("Lista guardada en " + ruta)