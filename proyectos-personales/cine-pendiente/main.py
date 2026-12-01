# Archivo que arranca la aplicación
import sys
from PySide6.QtWidgets import QApplication
from ventana_principal import VentanaPrincipal

app = QApplication(sys.argv)

# Carga la hoja de estilos y se la aplica a toda la aplicación
with open("estilo.qss", "r", encoding="utf-8") as f:
    app.setStyleSheet(f.read())

if __name__ == "__main__":
    ventana = VentanaPrincipal()
    ventana.mostrar()
    sys.exit(app.exec())