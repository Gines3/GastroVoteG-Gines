GastroVote

Autor: Ginés Rodríguez Morales
Tecnología: Java (Android Studio)
Proyecto: GastroVote – Aplicación Android para valorar tapas.

Descripción del proyecto

GastroVote es una aplicación Android desarrollada en Java cuyo objetivo es permitir la valoración de tapas mediante una interfaz sencilla e intuitiva.

El proyecto se desarrolla utilizando Android Studio, Java y XML para la creación de las interfaces gráficas.


<<Entrega 1>> 
Lo implementado en la Entrega 1:
Funcionalidades implementadas

Selección de bares: navegación entre 8 bares mediante botones anterior y siguiente.

Información de las tapas: visualización del nombre, descripción, precio base y valoración media de cada tapa.

Sistema de favoritos: posibilidad de marcar y desmarcar bares como favoritos.

Formulario de reseñas: selección del tamaño de la tapa, puntuación de 0 a 5 estrellas y valoración de calidad-precio.

Etiquetas: selección de características de las tapas: vegetariana, sin gluten y picante.

Me gusta: interruptor para indicar si la tapa ha gustado.

Descuento de estudiante: aplicación de un descuento del 10 % sobre el precio.

Comentarios: campo de texto opcional con un límite de 200 caracteres y contador actualizado.

Publicación de reseñas: validación de la puntuación y cálculo del precio final según el tamaño y el descuento.

Resumen de reseñas: presentación de los datos de la reseña publicada.

Limpieza del formulario: confirmación antes de borrar los datos introducidos.

Progreso de la ruta: contador y barra de progreso que registran los bares distintos visitados mediante reseñas.

Logro «Crítico gastronómico»: diálogo especial al publicar reseñas en tres bares diferentes.

Internacionalización: traducción de la interfaz al español y al inglés.

Modo oscuro: adaptación de los colores de la aplicación al tema oscuro del dispositivo.

Recursos y diseño

Textos centralizados en strings.xml y values-en/strings.xml.

Datos de bares y tapas organizados en arrays.xml.

Colores definidos en recursos para los modos claro y oscuro.

Estilos reutilizables para mantener la coherencia visual de la interfaz.


## Tabla de pruebas

| Nº | Prueba realizada | Resultado esperado | Resultado obtenido |
|---|---|---|---|
| 1.1 | Small Phone en vertical | La pantalla se adapta y permite desplazarse para ver todo el contenido. | Se ve bien y se puede desplazar por toda la pantalla. |
| 1.2 | Medium Tablet en vertical | La interfaz se muestra correctamente en una pantalla de mayor tamaño. | Se ve bien, con más espacio al ser una pantalla más grande, y permite desplazarse. |
| 2.1 | Tema claro | Los textos y elementos se visualizan correctamente. | Correcto. |
| 2.2 | Tema oscuro | Los colores se adaptan al tema oscuro. | Correcto. |
| 3.1 | Idioma español | Todos los textos aparecen en español. | Todos los textos aparecen en español. |
| 3.2 | Idioma inglés | Todos los textos aparecen en inglés. | Los textos aparecen en inglés, excepto aquellos que, según la documentación, no deben traducirse. |
| 4.1 | Tamaño de fuente del sistema al máximo | Los textos siguen siendo legibles y no se solapan. | Siguen siendo legibles y no se solapan. |
| 5.1 | Navegación con ◀ y ▶ | Se recorren los 8 bares y funciona el salto circular entre el primero y el último, y viceversa. | Se recorren los 8 bares y se puede pasar del primero al último y del último al primero. |
| 5.2 | Publicar sin estrellas | La aplicación impide publicar la reseña. | Impide publicar la reseña y muestra un Toast avisando de que hay que seleccionar estrellas. |
| 5.3 | Precio con los tres tamaños sin descuento | El precio se calcula correctamente según el tamaño seleccionado. | El precio se calcula correctamente. |
| 5.4 | Precio con los tres tamaños y descuento | Se aplica correctamente el descuento del 10 %. | El precio se calcula correctamente y se aplica el descuento del 10 %. |
| 5.5 | Reseñar dos veces el mismo bar | El contador de bares visitados no aumenta por segunda vez. | El contador no aumenta al reseñar por segunda vez el mismo bar. |
| 5.6 | Cancelar el diálogo de Limpiar | El formulario conserva los datos introducidos. | Los datos del formulario se conservan al cancelar. |

##Capturas de pantalla, guardadas en la carpeta docs/capturas/ del repositorio.
Capturas: Las capturas las hice la mayoria en modo oscuro, en ingles, vertical como dijo el documento(excepto las que se tenian que hacer en español
1.1 https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso1.1.png 
1.2 https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso1.2.png
2.1 https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso2.1.png
2.2(las demás estan en modo oscuro)
3.1 https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso3.1.png
3.2 las demás estan en ingles
4.1 https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso4.1.png
5.1 https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso5.1.png
5.2 https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso5.2.png
5.3 https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso5.3.1.png
https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso5.3.2.png
https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso5.3.3.png
5.4 
https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso5.4.1.png
https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso5.4.2.png
https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso5.4.3.png
5.5 Las capturas de 5.3 y 5.4 son en el mismo bar, no sube el contador
5.6 https://github.com/Gines3/GastroVoteG-Gines/blob/main/docs/capturas/Caso5.6.png (muestro el menu de cancelar, si se cancela no se borra)


### Problema de diseño detectado con Layout Inspector
El boton Me gusta no tenia color
Lo solucione asignandole el color principal(en este caso naranja), ahora se ve bien

Limitaciones conocidas

Las reseñas no se guardan permanentemente; al cerrar la aplicación se pierden.

Los favoritos se mantienen mientras la aplicación está abierta, pero no se conservan al reiniciarla.

La aplicación utiliza un catálogo de 8 bares predefinidos y no permite añadir bares nuevos.

Hay datos que no se han implementado como la direccion y el Telefono

Ayudas externas: youtube, w3schools, las paginas webs del modulo , traductor ingles 

<<Entrega 2>> 
Entrega 2 – UT3

Funcionalidades implementadas

Navegación entre las distintas pantallas de la aplicación mediante Activities e Intents.

Listado de los ocho bares con acceso a sus fichas individuales.

Visualización de información de cada bar: tapa, descripción, precio, valoración, dirección y teléfono.

Publicación de reseñas y devolución del resultado a la ficha del bar.

Gestión de bares favoritos y reseñas realizadas.

Almacenamiento de preferencias mediante SharedPreferences: nombre del usuario, notificaciones, favoritos y bares reseñados.

Pantalla de ajustes para modificar el nombre y activar o desactivar las notificaciones.

Menú de opciones con acceso a Ajustes, Acerca de y Compartir.

Comunicación con otras aplicaciones mediante Intents implícitos: teléfono, navegador, Google Maps y compartir.

Detección del estado de conexión y desactivación del botón Web cuando no hay conexión.

Sistema de notificaciones con canal propio y solicitud del permiso en Android 13 o superior.

Conservación de los datos del formulario al girar la pantalla.

Diagrama: 
MainActivity
    |
    |---- AjustesActivity
    |
    |---- Acerca de (diálogo)
    |
    |---- RutaActivity
              |
              |---- DetalleBarActivity
                         |
                         |---- Llamar
                         |---- Web
                         |---- Cómo llegar
                         |---- Compartir
                         |
                         |---- ResenaActivity
                                   |
                                   |---- Devuelve reseña

### 1. Recorrido completo de la aplicación

Se comprueba el recorrido desde la pantalla principal hasta la publicación de una reseña y la vuelta a la ficha del bar.

- [Entrega2.1.1.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.1.1.png)
- [Entrega2.1.2.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.1.2.png)
- [Entrega2.1.3.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.1.3.png)
- [Entrega2.1.4.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.1.4.png)
- [Entrega2.1.5.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.1.5.png)

### 2. Giro de pantalla

Se comprueba que los datos introducidos en el formulario de reseña se conservan al girar la pantalla, sin perder los cambios realizados.

- [Entrega2.2.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.2.png)

### 3. Persistencia de datos

Se cierra la aplicación por completo y se vuelve a abrir para comprobar que se conservan las preferencias y los datos guardados.

- [Entrega2.3.1.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.3.1.png)
- [Entrega2.3.2.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.3.2.png)
- [Entrega2.3.3.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.3.3.png)
- [Entrega2.3.4.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.3.4.png)

### 4. Intents implícitos

Se comprueba el funcionamiento de las cuatro acciones externas desde la ficha de un bar, utilizando un emulador con Google Play:

- Llamar al establecimiento.
- Abrir su página web.
- Consultar cómo llegar mediante Maps.
- Compartir la información del bar.

Capturas:

- [Entrega2.4.1.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.4.1.png)
- [Entrega2.4.2.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.4.2.png)
- [Entrega2.4.3.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.4.3.png)
- [Entrega2.4.4.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.4.4.png)

### 5. Modo avión y conexión

Se activa el modo avión para comprobar que la aplicación detecta la ausencia de conexión y desactiva el botón para abrir la página web.

- [Entrega2.5.1.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.5.1.png)
- [Entrega2.5.2.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.5.2.png) (la letra es pequeña)

### 6. Notificaciones y permisos

Se comprueba el comportamiento de las notificaciones con la opción activada y desactivada desde los ajustes de GastroVote, así como con el permiso de notificaciones concedido y denegado desde Android.

- [Entrega2.6.1.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.6.1.png)
- [Entrega2.6.2.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.6.2.png)
- [Entrega2.6.3.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.6.3.png)
- [Entrega2.6.4.png](https://github.com/Gines3/GastroVoteG-Gines/blob/entrega2/docs/capturas/Entrega2.6.4.png)



Limitaciones conocidas

Los teléfonos, direcciones y páginas web utilizados en los bares son datos de ejemplo para probar las funcionalidades de la aplicación.

Las páginas web de ejemplo no corresponden a sitios oficiales de los establecimientos.
