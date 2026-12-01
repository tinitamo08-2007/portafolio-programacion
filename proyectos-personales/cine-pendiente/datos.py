# Aquí se guardan y se leen las películas en un fichero JSON.
import json
from Pelicula import Pelicula


# Lee el fichero JSON y devuelve una lista de objetos Pelicula
def cargar_peliculas(ruta):
    peliculas = []
    # Intentamos abrir el fichero y leer los datos, si no existe, devolvemos la lista vacía
    try:
        # Abrir y leer el archivo JSON
        with open(ruta, "r", encoding="utf-8") as f:
            datos = json.load(f)

        # Acceder a los datos
        cineinfo = datos["cineinfo"]

        # Convertimos cada diccionario del JSON en un objeto Pelicula
        for pelicula_json in cineinfo["peliculas"]:
            # Creamos un objeto Pelicula con los datos del diccionario
            pelicula = Pelicula(
                pelicula_json["titulo"],
                pelicula_json["genero"],
                pelicula_json["fecha"],
                pelicula_json["ganas"],
                pelicula_json["vista"],
                pelicula_json["notas"]
            )
            # Agregamos el objeto Pelicula a la lista
            peliculas.append(pelicula)
    except FileNotFoundError:
        # Si el fichero no existe todavía, empezamos con la lista vacía
        print("No existe el fichero, empezamos con la lista vacía")
    return peliculas


# Escribe la lista de objetos Pelicula en el fichero JSON
def guardar_peliculas(ruta, peliculas):
    # Convertimos cada objeto Pelicula en un diccionario para el JSON
    lista_json = []
    for pelicula in peliculas:
        pelicula_json = {
            "titulo": pelicula.titulo,
            "genero": pelicula.genero,
            "fecha": pelicula.fecha,
            "ganas": pelicula.ganas,
            "vista": pelicula.vista,
            "notas": pelicula.notas
        }
        lista_json.append(pelicula_json)

    # Metemos la lista dentro de los dos objetos
    datos = {"cineinfo": {"peliculas": lista_json}}

    # Abrir y escribir el archivo JSON
    with open(ruta, "w", encoding="utf-8") as f:
        json.dump(datos, f)
