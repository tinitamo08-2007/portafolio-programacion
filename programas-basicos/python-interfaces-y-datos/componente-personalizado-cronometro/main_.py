import sys
from PySide6.QtWidgets import QApplication
from PySide6.QtUiTools import QUiLoader
from logica_cronometro import CronometroUI

loader = QUiLoader()
app = QApplication(sys.argv)
loader.registerCustomWidget(CronometroUI)
window = loader.load("ventana.ui")
window.show()
app.exec()