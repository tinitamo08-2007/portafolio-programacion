# -*- coding: utf-8 -*-

################################################################################
## Form generated from reading UI file 'cronometro.ui'
##
## Created by: Qt User Interface Compiler version 6.11.2
##
## WARNING! All changes made in this file will be lost when recompiling UI file!
################################################################################

from PySide6.QtCore import (QCoreApplication, QDate, QDateTime, QLocale,
    QMetaObject, QObject, QPoint, QRect,
    QSize, QTime, QUrl, Qt)
from PySide6.QtGui import (QBrush, QColor, QConicalGradient, QCursor,
    QFont, QFontDatabase, QGradient, QIcon,
    QImage, QKeySequence, QLinearGradient, QPainter,
    QPalette, QPixmap, QRadialGradient, QTransform)
from PySide6.QtWidgets import (QApplication, QCheckBox, QFrame, QHBoxLayout,
    QLabel, QPushButton, QSizePolicy, QTimeEdit,
    QVBoxLayout, QWidget)
import imagen_rc

class Ui_Cronometro(object):
    def setupUi(self, Cronometro):
        if not Cronometro.objectName():
            Cronometro.setObjectName(u"Cronometro")
        Cronometro.resize(400, 218)
        Cronometro.setStyleSheet(u"/*fondo*/\n"
"QWidget#Cronometro{\n"
"	background-color: 	#fff0f5;\n"
"}\n"
"/*texto del aviso*/\n"
"QCheckBox{\n"
"	color:#8a3b5c\n"
"}\n"
"\n"
"QTimeEdit{\n"
"	background-color: white;\n"
"    color: #8a3b5c;\n"
"    border: 1px solid #f48fb1;\n"
"    border-radius: 6px;\n"
"    padding: 3px 6px;\n"
"}\n"
"\n"
"/*pantalla del tiempo*/\n"
"QLabel#label_tiempo{\n"
"	 background-color: white;\n"
"    color: #c2185b;\n"
"    border: 2px solid #e75480;\n"
"    border-radius: 10px;\n"
"    padding: 8px;\n"
"}\n"
"\n"
"/*Botones*/\n"
"QPushButton{\n"
"	background-color: #f8bbd0;\n"
"    border: 1px solid #f48fb1;\n"
"    border-radius: 10px;\n"
"    padding: 6px;\n"
"}")
        self.verticalLayout = QVBoxLayout(Cronometro)
        self.verticalLayout.setObjectName(u"verticalLayout")
        self.horizontalLayout = QHBoxLayout()
        self.horizontalLayout.setObjectName(u"horizontalLayout")
        self.chk_avisar = QCheckBox(Cronometro)
        self.chk_avisar.setObjectName(u"chk_avisar")

        self.horizontalLayout.addWidget(self.chk_avisar)

        self.time_aviso = QTimeEdit(Cronometro)
        self.time_aviso.setObjectName(u"time_aviso")

        self.horizontalLayout.addWidget(self.time_aviso)


        self.verticalLayout.addLayout(self.horizontalLayout)

        self.label_tiempo = QLabel(Cronometro)
        self.label_tiempo.setObjectName(u"label_tiempo")
        font = QFont()
        font.setPointSize(20)
        self.label_tiempo.setFont(font)
        self.label_tiempo.setFrameShape(QFrame.Shape.Box)
        self.label_tiempo.setAlignment(Qt.AlignmentFlag.AlignCenter)

        self.verticalLayout.addWidget(self.label_tiempo)

        self.btn_play = QPushButton(Cronometro)
        self.btn_play.setObjectName(u"btn_play")
        icon = QIcon()
        icon.addFile(u":/imagenes/pausa.png", QSize(), QIcon.Mode.Normal, QIcon.State.Off)
        self.btn_play.setIcon(icon)
        self.btn_play.setIconSize(QSize(48, 48))

        self.verticalLayout.addWidget(self.btn_play)

        self.btn_pausa = QPushButton(Cronometro)
        self.btn_pausa.setObjectName(u"btn_pausa")
        icon1 = QIcon()
        icon1.addFile(u":/imagenes/pausa.jpg", QSize(), QIcon.Mode.Normal, QIcon.State.Off)
        self.btn_pausa.setIcon(icon1)
        self.btn_pausa.setIconSize(QSize(48, 48))

        self.verticalLayout.addWidget(self.btn_pausa)


        self.retranslateUi(Cronometro)

        QMetaObject.connectSlotsByName(Cronometro)
    # setupUi

    def retranslateUi(self, Cronometro):
        Cronometro.setWindowTitle(QCoreApplication.translate("Cronometro", u"cronometro", None))
        self.chk_avisar.setText(QCoreApplication.translate("Cronometro", u"avisar cuendo llegue a ...", None))
        self.time_aviso.setDisplayFormat(QCoreApplication.translate("Cronometro", u"H:mm:ss", None))
        self.label_tiempo.setText(QCoreApplication.translate("Cronometro", u"00:00:00", None))
        self.btn_play.setText("")
        self.btn_pausa.setText("")
    # retranslateUi

