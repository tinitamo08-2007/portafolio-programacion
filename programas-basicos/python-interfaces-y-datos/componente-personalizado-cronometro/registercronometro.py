from logica_cronometro import CronometroUI
from PySide6.QtDesigner import QPyDesignerCustomWidgetCollection

TOOLTIP = "Cronómetro"
DOM_XML = """
<ui language='c++'>
    <widget class='CronometroUI' name='cronometro'>
        <property name='geometry'>
            <rect>
                <x>0</x>
                <y>0</y>
                <width>400</width>
                <height>250</height>
            </rect>
        </property>
    </widget>
</ui>
"""

QPyDesignerCustomWidgetCollection.registerCustomWidget(CronometroUI, module="logica_cronometro",
                                                       tool_tip=TOOLTIP, xml=DOM_XML, group="Display Widgets",
                                                       icon=":/imagenes/pausa.png")