Diseño de los tipos de datos fundamentales

1. Introducción

Este documento describe el diseño de los tipos de datos fundamentales de la biblioteca FP.

2. Tipos de datos

Se contemplan los siguientes tipos:

Option: representa valores que pueden existir o estar ausentes.

Either: representa dos posibles resultados, normalmente un resultado correcto o un error.

Result: representa el resultado satisfactorio o fallido de una operación.

3. Objetivos del diseño

Facilitar la gestión de valores opcionales.

Evitar el uso innecesario de valores nulos.

Gestionar errores de forma funcional.

Facilitar la composición de operaciones.

Commit 2 — Diseño de las abstracciones funcionales

Mensaje:
docs: documentar el diseño de las abstracciones funcionales

Contenido de docs/abstracciones-funcionales.md:

Diseño de las abstracciones funcionales

1. Introducción

Se describen las abstracciones que servirán como base para las operaciones funcionales de la biblioteca.

2. Abstracciones principales

Functor: permite transformar valores dentro de un contexto mediante map.

Applicative: permite aplicar funciones a valores dentro de un contexto.

Monad: permite encadenar operaciones mediante flatMap o equivalente.

Semigroup: permite combinar valores mediante una operación asociativa.

Monoid: incorpora una operación de combinación y un elemento neutro.

3. Utilidades previstas

También se contempla el diseño de:

Composición de funciones.

Currificación.

Aplicación parcial.

Funciones de orden superior.

Transformación, filtrado y reducción de colecciones.

4. Resultado esperado

Disponer de una descripción clara de los componentes que se implementarán en la biblioteca FP.