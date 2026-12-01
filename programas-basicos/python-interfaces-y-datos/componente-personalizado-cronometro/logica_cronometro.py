from PySide6.QtWidgets import QWidget
from PySide6.QtCore import QTime, QTimer, Qt
from ui_cronometro import Ui_Cronometro
from PySide6.QtWidgets import QWidget, QMessageBox

class CronometroUI(QWidget):

    def __init__(self, parent=None):
        super().__init__(parent)

        #diseño
        self.ui = Ui_Cronometro()
        self.ui.setupUi(self)

        #fondo dentro de la ventana principal
        self.setAttribute(Qt.WidgetAttribute.WA_StyledBackground, True)

        #empezar el tiempo en 0
        self.tiempo = QTime(0, 0, 0)

        #se crea el reloj que llama a la funcion que suma cada segundo
        self.timer = QTimer()
        self.timer.timeout.connect(self.sumar_segundos)

        #Boton del play
        self.ui.btn_play.clicked.connect(self.empezar)

        #boton de pausa
        self.ui.btn_pausa.clicked.connect(self.pausar)


    def empezar(self):
        self.timer.start(1000)
        self.ui.btn_play.setEnabled(False)
        self.ui.btn_pausa.setEnabled(True)

    def pausar(self):
        self.timer.stop()
        self.ui.btn_play.setEnabled(True)
        self.ui.btn_pausa.setEnabled(False)

    def sumar_segundos(self):
        self.tiempo = self.tiempo.addSecs(1)
        self.ui.label_tiempo.setText(self.tiempo.toString("hh:mm:ss"))

        if self.ui.chk_avisar.isChecked() and self.tiempo == self.ui.time_aviso.time():
            self.timer.stop()
            QMessageBox.information(self, "Aviso", "¡El tiempo ha llegado al límite establecido!")