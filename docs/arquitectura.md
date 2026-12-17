# Arquitectura de Biblioteca-FP

El programa está dividido en tres clases para separar interfaz, datos y lógica de negocio.

| Clase | Responsabilidad |
|---|---|
| `Main` | Leer opciones y mostrar resultados por consola. |
| `Libro` | Representar el ID, título, autor y prestatario mediante un record. |
| `Biblioteca` | Mantener el catálogo y gestionar las operaciones de alta, préstamo, devolución y baja. |

`Main` llama a los métodos de `Biblioteca`; esta clase utiliza un `LinkedHashMap<Integer, Libro>` para almacenar los libros y conservar el orden de inserción. Un libro está disponible cuando `prestatario` es `null`. Al prestar o devolver, se crea un nuevo record con el estado actualizado. El ID es secuencial y no se reutiliza durante una ejecución.

Los datos residen en RAM. Esta versión no implementa búsquedas, categorías, plazos de devolución ni persistencia en disco. Son posibilidades de mejora, no requisitos obligatorios: cada alumno debe imaginar tres mejoras propias para el Reto 1.2.

2. Arquitectura general

La biblioteca se organizará mediante módulos independientes, agrupados según el tipo de funcionalidad que proporcionan.

Se proponen los siguientes módulos:

2.1. Tipos de datos

Contendrá las estructuras utilizadas para representar valores y resultados de operaciones.

Ejemplos:

Option.

Either.

Result.

2.2. Abstracciones funcionales

Contendrá las interfaces o abstracciones que definen comportamientos comunes.

Ejemplos:

Functor.

Applicative.

Monad.

Semigroup.

Monoid.

2.3. Utilidades funcionales

Incluirá herramientas para facilitar el trabajo con funciones y datos.

Ejemplos:

Composición de funciones.

Currificación.

Aplicación parcial.

Transformación de estructuras.

2.4. Pruebas

Contendrá las pruebas automatizadas destinadas a verificar el comportamiento de los diferentes componentes.

3. Responsabilidades de los módulos

Cada módulo tendrá una responsabilidad concreta y evitará asumir funcionalidades que correspondan a otros componentes.

Los tipos de datos proporcionarán las estructuras necesarias, las abstracciones definirán comportamientos compartidos y las utilidades ofrecerán operaciones auxiliares.
