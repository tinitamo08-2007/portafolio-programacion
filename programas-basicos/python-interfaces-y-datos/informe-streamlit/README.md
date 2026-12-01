# Reto Streamlit: informe de álbumes

App en Streamlit que lee la tabla `albums` de `chinook.db`, la filtra con un `SELECT`, la enseña con un gráfico y deja descargar el informe en HTML.

## Carpeta

Tiene que haber estos dos ficheros juntos:

- `informe.py`
- `chinook.db`

## Cómo arrancarlo (Windows)

1. Abre la terminal (cmd) dentro de la carpeta del proyecto.

2. Activa el entorno virtual:

   ```
   venv\Scripts\activate
   ```

   Si no existe la carpeta `venv`, créala primero con `python -m venv venv`.

3. Instala las librerías (solo hace falta la primera vez):

   ```
   pip install streamlit pandas matplotlib
   ```

4. Arranca la app:

   ```
   streamlit run informe.py
   ```

5. Se abre sola en el navegador, en `http://localhost:8501`. Pulsa **Descargar informe HTML** para bajar el informe.

6. Para pararla, vuelve a la terminal y pulsa `Ctrl + C`.

## Si algo falla

- `streamlit` no se reconoce: usa `python -m streamlit run informe.py`.
- `no such table: albums`: `chinook.db` no está en la misma carpeta que `informe.py`.
- La primera vez te puede pedir un email: pulsa Enter sin escribir nada.
