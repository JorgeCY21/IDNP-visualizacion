# Integrantes:
- Condorios Yllapuma Jorge Enrique
- Umasi Coaguila Geraldine Marjorie

Link directo código principal: https://github.com/JorgeCY21/IDNP-visualizacion/blob/main/app/src/main/java/com/example/idnp/MainActivity.kt

# Funcionalidad principal y descripción del código

La aplicación permite modificar el nombre de un curso existente dentro de una lista predefinida de cursos relacionados con Ingeniería de Sistemas.
El usuario ingresa el ID y el nuevo nombre del curso, y al presionar “Modificar”, la lista se actualiza automáticamente en pantalla sin necesidad de recargar la interfaz.

Principales componentes del código
mutableStateListOf
val cursos = remember { mutableStateListOf(...) }


Esta es la pieza más importante del código.
mutableStateListOf crea una lista reactiva u observable, lo que significa que cada vez que se modifica (por ejemplo, al cambiar el nombre de un curso), Jetpack Compose detecta el cambio y recompone automáticamente la interfaz.
Esto garantiza que la lista mostrada (LazyColumn) siempre esté actualizada.

OutlinedTextField

Se utiliza para capturar los datos ingresados por el usuario:

ID del curso (para identificar qué elemento se modificará).

Nuevo nombre (para reemplazar el nombre anterior).

Estos campos usan variables de estado (remember { mutableStateOf(...) }), lo que permite que Compose almacene y recuerde el texto escrito mientras la pantalla está activa.

Button – Modificar
Button(onClick = { ... }) { Text("Modificar") }


Cuando el usuario presiona este botón:

Se valida el ID ingresado.

Se busca el curso con ese ID en la lista.

Si existe, se crea una copia del objeto (copy(nombre = nuevoNombre.text)) con el nuevo nombre.

Se reemplaza en la lista, lo que dispara la recomposición automática.

Finalmente, se muestra un mensaje Toast confirmando la acción.

Button – Ver/Ocultar Lista

Permite mostrar u ocultar la lista de cursos sin eliminar los datos.
Esto se maneja con un valor booleano (mostrarLista) que alterna entre true y false, actualizando dinámicamente la interfaz.

LazyColumn
LazyColumn {
    items(cursos) { curso -> ... }
}


Muestra los cursos de forma eficiente, renderizando solo los elementos visibles en pantalla.
Cuando un curso se modifica, solo ese ítem se recompone, evitando volver a dibujar toda la lista.
Esto mejora el rendimiento, incluso con grandes cantidades de datos.

Toast

Se utiliza para mostrar mensajes temporales al usuario (por ejemplo, si el ID no existe o si la modificación fue exitosa), mejorando la interacción y la experiencia de uso.

Resumen

El código combina estado reactivo, renderizado eficiente y actualización automática de la interfaz.
Gracias a mutableStateListOf, cualquier cambio en los datos se refleja instantáneamente en pantalla, haciendo que el sistema sea fluido, moderno y eficiente.
