# app_dos_pantallas

App Flutter con dos pantallas (Android e iOS). Basada en el ejemplo hola_mundo_widgets de clase.

## Como ejecutarla
1. Abrir esta carpeta en Android Studio.
2. En la terminal: `flutter create .` (anade la carpeta ios y lo que falte) y despues `flutter pub get`.
3. Ejecutar con un emulador o un movil: `flutter run`.

## Archivos
- lib/main.dart: arranca la app.
- lib/mis_widgets/myapp.dart: MaterialApp, indica la primera pantalla.
- lib/mis_widgets/pantalla_inicio.dart: primera pantalla (Stateless) con el boton para navegar.
- lib/mis_widgets/pantalla_lista.dart: segunda pantalla (Stateful) con el ListView, el contador y el boton de volver.
- assets/images/: imagenes.
