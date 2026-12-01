import sys
from PySide6.QtWidgets import QApplication
from logica_cronometro import CronometroUI

if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = CronometroUI()
    ventana.show()
    sys.exit(app.exec())