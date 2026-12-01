import 'package:flutter/material.dart';

// Importamos la primera pantalla
import 'pantalla_inicio.dart';

class MyApp extends StatelessWidget {
  const MyApp({Key? key}) : super(key: key);

  // Construccion del componente raiz de la aplicacion
  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      title: 'Mi app',
      home: PantallaInicio(), // Definido en otro fichero
    );
  }
}
