# Tres en raya contra una IA imbatible

Juego del tres en raya para la terminal, escrito en Java, en el que juegas contra una IA que calcula siempre la mejor jugada posible con el algoritmo minimax. Si juegas perfecto, empatas; si te equivocas, gana ella.

## Cómo se juega

- Tú juegas con `o` y empiezas siempre. La IA juega con `x`.
- Las casillas libres muestran su número (del 1 al 9). Escribe el número de la casilla donde quieres poner tu ficha y pulsa Enter.
- Si escribes algo que no vale (una letra, un número fuera de rango o una casilla ocupada), el programa te avisa y vuelve a pedirte la jugada sin cerrarse.

## Cómo ejecutarlo

Necesitas un JDK de Java 8 o superior.

```
javac Tictactoe.java
java Tictactoe
```

También puedes abrir el archivo en Eclipse (u otro IDE) y ejecutar la clase `tictactoe`.

## Ejemplo de partida

Al empezar:

```
 CASILLA (1-9)

 1  |  2  |  3
- - + - - + - -
 4  |  5  |  6
- - + - - + - -
 7  |  8  |  9
```

Tras jugar el centro, la IA responde en una esquina:

```
 CASILLA (1-9)

 1  |  2  |  x
- - + - - + - -
 4  |  o  |  6
- - + - - + - -
 7  |  8  |  9
```

Y una partida que termina con victoria de la IA después de un error del jugador:

```
 1  |  o  |  x
- - + - - + - -
 o  |  o  |  x
- - + - - + - -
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

```
                  IA elige (MÁXIMO)
                 /                 \
          juega A                   juega B
   humano elige (MÍNIMO)      humano elige (MÍNIMO)
      /          \                /          \
    +1           -1             0            +1
        A vale -1                  B vale 0
                  => la IA juega B
```

Por eso la IA no depende de que el humano juegue mal: siempre da por hecho que él elige la mejor respuesta.

### Cómo está escrito

- `tresEnRaya` devuelve la nota de un tablero terminado (`1` gana la `x`, `-1` gana la `o`, `0` empate) o `-2` si la partida sigue.
- `ia` es **recursiva**. Para cada casilla libre coloca una ficha en una copia del tablero, se llama a sí misma con el turno contrario, deshace la jugada y se queda con la mejor nota según de quién sea el turno.
- La llamada original (cuando el tablero de trabajo todavía es igual al real) no devuelve una nota sino la **casilla elegida**, calculada con `mejor`. Las demás llamadas solo devuelven notas al nivel de arriba.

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

- Solo hay modo difícil, y el humano empieza siempre con `o`.
- Se podrían añadir niveles fácil y medio (jugada al azar mezclada con minimax), elegir quién empieza, un modo de dos jugadores y un marcador.
- La IA trata igual ganar en una jugada que ganar en cinco, así que a veces da rodeos antes de rematar.
- `tresEnRaya` repite una comprobación por cada línea; se podría recorrer una matriz con las ocho líneas.
- Se crea un `Scanner` nuevo en cada lectura; lo correcto sería uno solo compartido.
- Falta un test automático que juegue todas las partidas posibles y compruebe que la IA nunca pierde.
- Interfaz gráfica con JavaFX o Swing.

## Autor
Codigo original del autor
Documentacion redactada con ayuda de Claude
Miguel Sousa Da Silva, estudiante de 1º de DAM en la fecha de publicación. 03/12/2026 . GitHub: [miguelsousadasilva](https://github.com/miguelsousadasilva)
