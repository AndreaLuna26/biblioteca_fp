Plan de pruebas

1. Objetivo

Establecer un procedimiento para comprobar el funcionamiento de los componentes de la biblioteca FP.

2. Alcance

Se probarán:

Option, Either y Result.

Functor, Applicative y Monad.

Semigroup y Monoid.

Composición, currificación y aplicación parcial.

Funciones de orden superior y operaciones sobre colecciones.

3. Tipos de pruebas

Pruebas funcionales.

Pruebas de casos válidos.

Pruebas de casos inválidos.

4. Casos de prueba

Definir para cada componente:

Entrada de prueba.

Operación que se ejecuta.

Resultado esperado.

Incluir casos para los valores opcionales, errores, transformaciones, composición y operaciones algebraicas.

5. Criterios de aceptación

Todos los componentes principales tienen casos definidos.

Se incluyen casos válidos e inválidos.

Se contemplan casos límite.

Los resultados esperados están documentados.

El plan queda guardado en docs/plan-pruebas.md.