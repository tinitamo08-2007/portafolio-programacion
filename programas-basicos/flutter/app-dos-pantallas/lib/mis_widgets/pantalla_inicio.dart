import 'package:flutter/material.dart';

// Importamos la segunda pantalla
import 'pantalla_lista.dart';

// Primera pantalla (Stateless: no cambia nunca)
class PantallaInicio extends StatelessWidget {
  const PantallaInicio({Key? key}) : super(key: key);

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Inicio'),
      ),
      body: Center(
        // Column: un elemento debajo de otro
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            // Image: imagen de la carpeta assets
            Image.asset('assets/images/logo.png', width: 100),
            const Text('Peliculas de los 2000'),
            // Container: caja con color y la informacion
            Container(
              color: Colors.blue.shade100,
              padding: const EdgeInsets.all(20),
              child: const Text(
                'App con dos pantallas. En la segunda hay una lista '
                'con peliculas de los 2000. '
                'Hecha por valentina mendoza.',
              ),
            ),
            // Boton que navega a la segunda pantalla
            ElevatedButton(
              onPressed: () {
                Navigator.push(
                  context,
                  MaterialPageRoute(builder: (context) => const PantallaLista()),
                );
              },
              child: const Text('Ver lista'),
            ),
          ],
        ),
      ),
    );
  }
}
