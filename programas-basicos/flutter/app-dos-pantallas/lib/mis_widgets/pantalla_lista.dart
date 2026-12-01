import 'package:flutter/material.dart';

// Segunda pantalla (Stateful: el contador cambia al pulsar el boton)
class PantallaLista extends StatefulWidget {
  const PantallaLista({Key? key}) : super(key: key);

  @override
  State<PantallaLista> createState() => _PantallaListaState();
}

class _PantallaListaState extends State<PantallaLista> {
  // Contador de Me gusta
  int contador = 0;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Peliculas'),
      ),
      // ListView: lista con scroll
      body: ListView(
        children: [
          Text('Me gusta: $contador'),
          ListTile(
            leading: Image.asset('assets/images/anillos.png', width: 50),
            title: const Text('El Senor de los Anillos'),
            subtitle: const Text('2001. Frodo sale de la Comarca con el anillo.'),
          ),
          ListTile(
            leading: Image.asset('assets/images/gladiator.png', width: 50),
            title: const Text('Gladiator'),
            subtitle: const Text('2000. Un general romano busca venganza como gladiador.'),
          ),
          ListTile(
            leading: Image.asset('assets/images/shrek.png', width: 50),
            title: const Text('Shrek'),
            subtitle: const Text('2001. Un ogro rescata a una princesa.'),
          ),
          ListTile(
            leading: Image.asset('assets/images/piratas.png', width: 50),
            title: const Text('Piratas del Caribe'),
            subtitle: const Text('2003. El capitan Jack Sparrow y la perla negra.'),
          ),
          // Row: los dos botones uno al lado del otro
          Row(
            mainAxisAlignment: MainAxisAlignment.spaceEvenly,
            children: [
              ElevatedButton(
                onPressed: () {
                  // setState vuelve a dibujar la pantalla con el valor nuevo
                  setState(() {
                    contador = contador + 1;
                  });
                },
                child: const Text('Me gusta'),
              ),
              // Boton que vuelve a la pantalla anterior
              ElevatedButton(
                onPressed: () {
                  Navigator.pop(context);
                },
                child: const Text('Volver'),
              ),
            ],
          ),
        ],
      ),
    );
  }
}
