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

## 4. Estructura propuesta del proyecto

La organización inicial del repositorio será la siguiente:

```text
biblioteca-fp/
├── docs/
│   ├── objetivos-requisitos.md
│   ├── arquitectura.md
│   └── documentacion-inicial.md
├── src/
│   ├── data/
│   ├── abstractions/
│   └── utils/
├── tests/
├── README.md
└── .gitignore
```

Esta estructura es una propuesta inicial y podrá adaptarse al lenguaje y las herramientas utilizadas.

## 5. Relaciones entre módulos

Los módulos estarán relacionados de la siguiente manera:

- Los tipos de datos podrán implementar las abstracciones funcionales correspondientes.
- Las abstracciones establecerán comportamientos comunes para los diferentes tipos.
- Las utilidades podrán trabajar con funciones y estructuras proporcionadas por los demás módulos.
- Las pruebas verificarán individualmente los componentes y sus interacciones.

## 6. Criterios de diseño

La arquitectura seguirá estos principios:

- Separación de responsabilidades.
- Bajo acoplamiento entre módulos.
- Alta cohesión de los componentes.
- Reutilización de funcionalidades.
- Facilidad para incorporar nuevas abstracciones.
- Claridad en las interfaces públicas.

## 7. Evolución de la arquitectura

La arquitectura podrá ampliarse conforme se incorporen nuevas funcionalidades. Cualquier modificación deberá mantener la organización general y evitar dependencias innecesarias entre componentes.

## 8. Resultado esperado

Disponer de una arquitectura documentada que sirva como referencia para implementar, probar y mantener Biblioteca FP.
