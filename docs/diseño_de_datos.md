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