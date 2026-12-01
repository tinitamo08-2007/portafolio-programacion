import sqlite3                    # para conectar con la base de datos SQLite
import pandas as pd               # para guardar los datos en una tabla y manejarlos
import matplotlib.pyplot as plt   # para dibujar el gráfico
import streamlit as st            # para mostrar todo en una página web
import io        # para guardar la imagen en memoria, sin crear ficheros
import base64    # para convertir la imagen en texto y poder meterla en el HTML

# LEER LOS DATOS DE LA BASE DE DATOS
# se abre la conexión con el fichero chinook.db.

conexion = sqlite3.connect("chinook.db")

# Hacemos la consulta SQL y guardamos el resultado en "df" que es un DataFrame, una tabla de pandas.
# SELECT * coge todas las columnas de la tabla (AlbumId, Title, ArtistId).
# FROM albums de la tabla albums.
# WHERE title LIKE '%Rock%' este siendo el filtro ya que solo los álbumes cuyo título contiene "Rock".
# Los % significan "cualquier texto", así que sirve si "Rock" está al principio, en medio o al final.
df = pd.read_sql_query("SELECT * FROM albums WHERE title LIKE '%Rock%'", conexion)

# Cerramos la conexión, porque ya tenemos los datos guardados en df
conexion.close()

# MOSTRAR LA TABLA EN STREAMLIT
# Pone un título grande arriba de la página web.
st.title("Informe de Álbumes")

# Pinta la tabla df en la página
st.dataframe(df)

# EL GRÁFICO
# Agrupamos las filas que tienen el mismo ArtistId y contamos cuántas hay en cada grupo.
# y el resultado es una tabla con un artista por fila y el número de álbumes que tiene.
albumes_por_artista = df.groupby("ArtistId").count()

# Creamos la hoja de matplotlib donde se va a dibujar
# Devuelve la imagen entera y la zona donde van las barras
figura, ejes = plt.subplots()

# Dibujamos las barras con pandas
# .plot.bar es gráfico de barras
# y="AlbumId" la altura de cada barra es la cuenta de la columna AlbumId
# legend=False quita la leyenda, que no hace falta con una sola serie de datos
# ax=ejes le dice que dibuje en los ejes que hemos creado arriba
albumes_por_artista.plot.bar(y="AlbumId", legend=False, ax=ejes)

# Enseña la figura en la página de Streamlit.
st.pyplot(figura)


# CREAR EL INFORME HTML
# <meta charset='utf-8'> codificacion a español
# <h1>...</h1>   el título del informe
# df.to_html(index=False) convierte la tabla df en una tabla HTML
informe = "<meta charset='utf-8'><h1>Informe de Álbumes</h1>" + df.to_html(index=False)

# .style.bar() dibuja una barra dentro de cada celda según su valor
# así tenemos el gráfico dentro del HTML sin necesitar imágenes
informe += "<h2>Álbumes por artista</h2>"
informe += albumes_por_artista[["AlbumId"]].style.bar().to_html()

# BOTÓN PARA DESCARGAR EL INFORME
# label es el texto que sale en el botón
# data es lo que se descarga, que es el texto HTML guardado en la variable informe
# file_name es el nombre que tendrá el fichero al descargarlo
# mime="text/html" le dice al navegador que es un fichero HTML
st.download_button(
    label="Descargar informe HTML",
    data=informe,
    file_name="informe.html",
    mime="text/html",
)