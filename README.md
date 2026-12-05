# Tres en raya contra una IA imbatible

Juego del tres en raya para la terminal, escrito en Java, en el que juegas contra una IA que calcula siempre la mejor jugada posible con el algoritmo minimax. Si juegas perfecto, empatas; si te equivocas, gana ella.

## Dificultad percibida

**14/20  ▰▰▰▰▰▰▰▰▰▰▰▰▰▰▱▱▱▱▱▱  profundidad 3/7 · conceptos 11/13** 

Puntuación autopercibida de 1 a 20. La asigno yo según mi nivel en el momento de hacer el proyecto, así que no es una medida objetiva: el mismo proyecto me puntuaría distinto en otro momento. Se compone de dos partes:

│ **Profundidad (de 1 a 7):** la extensión del trabajo, es decir, cuánto hay que construir. Todo proyecto tiene algo de extensión, por lo que el mínimo es 1. El 7 es la mayor extensión de trabajo que puedo abarcar en el momento en que lo hago.  
│ **Conceptos (de 0 a 13):** la distancia entre lo que sé y lo que necesito para hacer el proyecto. Valoro el conjunto de conceptos necesarios según lo lejos que están de mi nivel actual. Un concepto que ya domino y sé aplicar al instante cuenta 0. Un concepto que no conozco nunca cuenta 0 y suelen partir del 5, aunque sea obvio, tengo que alcanzarlo, y la puntuación sube cuanto más lejos está. El 13 representa conceptos que no puedo alcanzar con mi nivel, algo que impediría terminar el proyecto, así que un proyecto terminado nunca llega a esa puntuación.  
  
## Cómo se juega

│ Tú juegas con `o` y empiezas siempre. La IA juega con `x`.  
│ Las casillas libres muestran su número (del 1 al 9). Escribe el número de la casilla donde quieres poner tu ficha y pulsa Enter.  
│ Si escribes algo que no vale (una letra, un número fuera de rango o una casilla ocupada), el programa te avisa y vuelve a pedirte la jugada sin cerrarse.  

## Cómo ejecutarlo

Necesitas un JDK de Java 8 o superior.

```
javac Tictactoe.java
java Tictactoe
```

También puedes abrir el archivo en Eclipse (u otro IDE) y ejecutar la clase `Tictactoe`.

## Ejemplo de partida

Al empezar:

```
 CASILLA (1-9)

 1  |  2  |  3
│ - + - - + - -  
 4  |  5  |  6
│ - + - - + - -  
 7  |  8  |  9
```

Tras jugar el centro, la IA responde en una esquina:

```
 CASILLA (1-9)

 1  |  2  |  x
│ - + - - + - -  
 4  |  o  |  6
│ - + - - + - -  
 7  |  8  |  9
```

Y una partida que termina con victoria de la IA después de un error del jugador:

```
 1  |  o  |  x
│ - + - - + - -  
 o  |  o  |  x
│ - + - - + - -  
 o  |  x  |  x
GANA LA IA
```

## Cómo piensa la IA

La IA no tiene una lista de jugadas memorizadas. En cada turno **simula todas las partidas posibles** que pueden salir del tablero actual y elige la jugada que le da el mejor resultado contra un rival que no falla.

Solo los tableros terminados tienen nota, y se puntúan desde el punto de vista de la IA:

| Resultado | Nota |
|---|---|
| Gana la IA | +1 |
| Empate | 0 |
| Gana el humano | -1 |

Las notas de las jugadas intermedias no se inventan: se calculan subiendo desde los finales con una regla sencilla. Cuando mueve la IA se queda con la nota **más alta** de sus opciones, y cuando mueve el humano se supone que elegirá la **más baja** para la IA, porque es lo mejor para él.

```text
                  ┌─────────────────────┐
                  │     IA · MÁXIMO     │
                  │      max(-1, 0)     │
                  └──────────┬──────────┘
                             │
              ┌──────────────┴──────────────┐
              ▼                             ▼
      ┌───────────────┐             ┌───────────────┐
      │    JUGADA A   │             │    JUGADA B   │
      │ Humano·MÍNIMO │             │ Humano·MÍNIMO │
      │  min(+1, -1)  │             │  min(0, +1)   │
      └───────┬───────┘             └───────┬───────┘
              │                             │
         ┌────┴────┐                   ┌────┴────┐
         ▼         ▼                   ▼         ▼
       ┌────┐    ┌────┐              ┌────┐    ┌────┐
       │ +1 │    │ -1 │              │  0 │    │ +1 │
       └────┘    └────┘              └────┘    └────┘

        A vale -1                      B vale 0
                                            │
                                            ▼
                                    ╔═══════════════╗
                                    ║  IA ELIGE B   ║
                                    ╚═══════════════╝
```

Por eso la IA no depende de que el humano juegue mal: siempre da por hecho que él elige la mejor respuesta.

### Cómo está escrito

│ `tresEnRaya` devuelve la nota de un tablero terminado (`1` gana la `x`, `-1` gana la `o`, `0` empate) o `-2` si la partida sigue.  
│ `ia` es **recursiva**. Para cada casilla libre coloca una ficha en una copia del tablero, se llama a sí misma con el turno contrario, deshace la jugada y se queda con la mejor nota según de quién sea el turno.  
│ La llamada original (cuando el tablero de trabajo todavía es igual al real) no devuelve una nota sino la **casilla elegida**, calculada con `mejor`. Las demás llamadas solo devuelven notas al nivel de arriba.  

## Estructura del código

| Método | Qué hace |
|---|---|
| `game` | Bucle principal de la partida |
| `mostrarTablero` | Dibuja el tablero con los números en las casillas libres |
| `imput` | Lee la jugada del humano y la valida |
| `ia` | Recursión minimax: nota de un tablero o casilla elegida |
| `mejor` | Devuelve la casilla con la nota más alta |
| `tresEnRaya` | Comprueba si hay ganador, empate o partida en curso |
| `iguales` | Compara dos tableros |
| `aux` | Devuelve una copia de un tablero |

Los métodos que deciden (`ia`, `mejor`, `tresEnRaya`, `iguales`, `aux`) no escriben nada por pantalla ni leen del teclado. Solo `game`, `mostrarTablero` e `imput` hablan con el usuario, así que se podría sustituir la terminal por una interfaz gráfica sin tocar la lógica.

## Limitaciones y próximos pasos

│ Solo hay modo difícil, y el humano empieza siempre con `o`.  
│ Se podrían añadir niveles fácil y medio (jugada al azar mezclada con minimax), elegir quién empieza, un modo de dos jugadores y un marcador.  
│ La IA trata igual ganar en una jugada que ganar en cinco, así que a veces da rodeos antes de rematar.  
│ `tresEnRaya` repite una comprobación por cada línea; se podría recorrer una matriz con las ocho líneas.  
│ Se crea un `Scanner` nuevo en cada lectura; lo correcto sería uno solo compartido.  
│ Falta un test automático que juegue todas las partidas posibles y compruebe que la IA nunca pierde.  
│ Interfaz gráfica con JavaFX o Swing.  

## Conceptos, recursos y aprendizajes incorporados

Al ser mi primer proyecto publicado, este apartado recoge tanto los recursos de Java que ya conocía y he puesto en práctica como los nuevos conocimientos adquiridos durante su desarrollo. En los siguientes proyectos incluiré únicamente aquellos conceptos que no haya aplicado anteriormente.

### Importaciones y librerías

│ **`java.util.Scanner`**: lectura de las jugadas del usuario mediante `nextInt()` y limpieza de la entrada pendiente mediante `nextLine()`.  
│ **`java.util.InputMismatchException`**: captura de errores producidos al introducir datos que no corresponden al tipo esperado.  
│ **`System`**: entrada de datos mediante `System.in` y representación del juego en la terminal mediante `System.out.println()`.  

### Fundamentos de Java

│ **Tipos de datos y variables** (`int`, `char`, `boolean`, `String`): almacenamiento de puntuaciones, fichas, estados y mensajes.  
│ **Operadores básicos** (aritméticos, lógicos, relacionales y de asignación): realización de cálculos, comparaciones y modificaciones de variables.  
│ **Manipulación de arrays unidimensionales**: representación del tablero, almacenamiento de puntuaciones, recorrido, copia, comparación y modificación de elementos.  
│ **Estructuras condicionales** (`if`, `else if`, `else`): toma de decisiones mediante condiciones simples, compuestas y anidadas.  
│ **Bucles** (`for`, `while`, `do-while`): recorrido de arrays, ejecución de la partida y validación de entradas.  
│ **Métodos**: división del programa en funcionalidades mediante parámetros, argumentos y valores de retorno.  
│ **Clases y objetos** (`class`, `public`, `static`, `new`): organización del programa e instanciación de objetos de librería.  
│ **Gestión de excepciones** (`try`, `catch`): recuperación de errores de entrada sin interrumpir la ejecución.  
│ **Paso de argumentos por valor**: transmisión de valores primitivos y referencias a arrays entre métodos.  
│ **Ámbito de variables**: gestión de variables locales, parámetros y variables de bloque.  

### Algoritmos y técnicas de programación

│ **Programación estructurada y modularización**: separación de la lógica del juego, la interacción con el usuario y la toma de decisiones de la IA.  
│ **Minimax**: algoritmo de decisión que permite seleccionar la jugada más favorable suponiendo que el adversario también juega de forma óptima.  
│ **Recursividad directa y ramificada**: exploración de múltiples posibilidades mediante llamadas de un método a sí mismo.  
│ **Backtracking**: modificación y restauración del tablero durante la exploración de posibles jugadas.  
│ **Búsqueda en profundidad (DFS)**: exploración de una rama de movimientos antes de continuar con la siguiente.  
│ **Búsqueda exhaustiva**: exploración de las posibles secuencias de movimientos.  
│ **Búsqueda lineal**: recorrido secuencial de arrays para localizar y comparar elementos.  
│ **Búsqueda de máximos y mínimos**: selección de las puntuaciones más favorables según el participante.  
│ **Árboles de decisiones implícitos**: representación de las posibles jugadas mediante los distintos niveles de recursividad.  
│ **Simulación y evaluación de estados**: reproducción de posibles situaciones futuras y valoración de sus resultados.  
│ **Valores centinela**: utilización de valores especiales para representar estados ajenos a las puntuaciones válidas.  
│ **Validación de entradas**: comprobación del tipo, rango y disponibilidad de las casillas seleccionadas.  
│ **Gestión de estados y turnos**: control de la evolución de la partida.  
│ **Detección de estados terminales**: identificación de victorias, derrotas y empates.  

### Decisiones de implementación

#### Comprensión e implementación de Minimax

No conocía el algoritmo Minimax antes de comenzar el proyecto. Lo descubrí durante la investigación sobre cómo desarrollar una IA imbatible, y comprender su funcionamiento fue la mayor dificultad del proyecto.

Inicialmente interpretaba que debía generar todos los resultados posibles, sumar sus puntuaciones y escoger la jugada con la mayor puntuación acumulada. El punto de inflexión fue comprender que el algoritmo no valora una jugada por la cantidad de resultados favorables que puede producir, sino por el resultado que puede garantizar suponiendo que ambos participantes juegan de forma óptima.

Entender que cada nivel de la recursividad debe conservar únicamente la puntuación máxima o mínima, dependiendo del turno, me permitió completar la implementación.

#### Recursividad y valores de retorno

Ya había utilizado la recursividad anteriormente en métodos para calcular factoriales y potencias, por lo que conocía conceptos como el caso base.

Lo más interesante en este proyecto fue aplicar la recursividad a un problema ramificado y conseguir que un mismo método devolviera información con distinto significado dependiendo del nivel de la simulación: una puntuación durante la exploración o la posición de la mejor jugada al regresar al nivel original.

#### Backtracking y reutilización del tablero

Decidí trabajar sobre una única copia del tablero original. Cada nivel de la recursividad añade una ficha y conserva los movimientos realizados en los niveles anteriores, permitiendo comprobar el estado acumulado mediante `tresEnRaya()`.

Al regresar al nivel anterior, únicamente se revierte el movimiento realizado en ese nivel. De esta manera puedo explorar diferentes posibilidades sin necesidad de crear una nueva copia del tablero en cada llamada recursiva.

#### Identificación del nivel original

Para diferenciar la llamada original de las llamadas internas, decidí comparar el tablero auxiliar con el tablero real.

Ambos tableros vuelven a ser iguales cuando se han revertido todos los movimientos de una rama y se regresa al nivel original. Esta fue la solución más sencilla que encontré en ese momento, ya que implementar un contador de profundidad me parecía más complicado.

#### Selección de la mejor jugada

Para encontrar la posición con mayor puntuación desarrollé un sistema de comparación mediante dos índices que avanzan por el array en función de sus respectivos valores.

Fue la primera solución funcional que encontré y decidí conservarla. Sin embargo, existen alternativas más sencillas, como recorrer el array manteniendo únicamente el índice del mayor valor encontrado hasta el momento.

#### Representación del tablero

Aunque ya había trabajado con arrays bidimensionales, decidí utilizar un array unidimensional de nueve caracteres porque permitía convertir directamente la entrada del usuario en el índice de una casilla.

Consideré utilizar un array bidimensional si encontraba una forma de simplificar significativamente la comprobación de las ocho posibles líneas ganadoras. Al no encontrar una solución que justificara introducir un sistema adicional de conversión de coordenadas, mantuve el array unidimensional.

#### Gestión de turnos

Representé los turnos mediante los valores `1` y `-1`, lo que permite alternar entre ambos participantes multiplicando el valor del turno por `-1`, sin necesidad de utilizar una estructura condicional para cambiar de turno. Sí utilizo un condicional para decidir qué ficha (`x` u `o`) corresponde a cada turno.

#### Elección de valores centinela

El valor `-2` fue elegido para representar una partida sin finalizar, ya que es distinto de las tres puntuaciones válidas: `-1`, `0` y `1`.

El valor `-50000`, utilizado para descartar las casillas ocupadas, procede de la primera versión del algoritmo, en la que sumaba las puntuaciones de los resultados posibles. Tomé como referencia las `8!` permutaciones de movimientos restantes y elegí un valor inferior a la peor suma contemplada.

Tras corregir el funcionamiento de Minimax, este valor dejó de ser necesario, aunque siguió cumpliendo su función. Actualmente sería suficiente utilizar `-2`, puesto que la puntuación válida más baja es `-1`.

### Dificultades y reflexión personal

Además de comprender Minimax, dediqué bastante tiempo a intentar encontrar una forma de comprobar las ocho posibles líneas ganadoras mediante un bucle, evitando repetir las comprobaciones. Finalmente opté por una solución más directa, comprobando individualmente cada una de ellas.

El resto de las dificultades fueron principalmente errores de sintaxis o despistes que pude identificar revisando y compilando el código.

Este proyecto me ha ayudado a desarrollar mi capacidad para encontrar distintas soluciones a un mismo problema utilizando los recursos de programación de los que dispongo actualmente.

Aunque algunas de mis soluciones no sean las más óptimas, considero importante haber sido capaz de encontrarlas y desarrollarlas por mi cuenta. Mi siguiente objetivo es mejorar no solo mi capacidad para encontrar soluciones funcionales, sino también para identificar aquellas que sean más sencillas, mantenibles y eficientes.

### Metodología de aprendizaje y uso de inteligencia artificial

Utilizo Claude como herramienta de aprendizaje y orientación durante el desarrollo de mis proyectos.

Su función consiste en proporcionarme los requisitos del programa y explicarme los conceptos teóricos necesarios para que posteriormente pueda aplicarlos por mi cuenta.

Tiene expresamente prohibido proporcionarme código, soluciones de implementación o correcciones directas.

Cuando me encuentro atascado en una fase avanzada del proyecto, le proporciono mi código para que me ayude a comprender los conceptos relacionados con los errores que estoy cometiendo. En el caso de errores más sencillos, como el uso de una variable incorrecta, únicamente debe señalar el fallo sin explicarme cómo corregirlo.

El objetivo de esta metodología es desarrollar mi autonomía, razonamiento lógico y capacidad de resolución de problemas, utilizando la inteligencia artificial como herramienta educativa y no como sustituto de la programación.

**Sobre la redacción de este README.** Las explicaciones técnicas del código se basan en el propio código del proyecto, y para redactarlas se ha utilizado Claude, que elaboró el borrador inicial a partir de mi código y que yo he revisado y adaptado. Las aportaciones personales, como las decisiones de implementación, las dificultades y las reflexiones, son mías y nacen de mi experiencia durante el desarrollo.

## Autor

Codigo original del autor.  

Miguel Sousa Da Silva, estudiante de 1º de DAM a fecha de publicación. 01/12/2026 . GitHub: [miguelsousadasilva](https://github.com/miguelsousadasilva)
