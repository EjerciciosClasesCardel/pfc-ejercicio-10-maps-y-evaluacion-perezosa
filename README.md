# Ejercicio 10 — Maps y evaluación perezosa

Fundamentos de Programación Funcional y Concurrente
Escuela de Ingeniería de Sistemas y Computación, Universidad del Valle
Carlos Andrés Delgado Saavedra

Cinco puntos sobre dos maneras de que una estructura trabaje por uno: un
`Map` que asocia y consulta sin recorrer, y un flujo que solo calcula lo que
alguien pide. Los tres primeros giran alrededor de un índice de palabras
—cada palabra con las líneas donde aparece— y se consultan con expresiones
`for`; los dos últimos construyen sucesiones infinitas con `LazyList` y
terminan en la criba de Eratóstenes.

## Un `Map` se recorre como parejas y se aplica como función

`Map[Llave, Valor]` extiende `Iterable[(Llave, Valor)]`, así que admite
`map`, `filter` y `for`, y en cada vuelta lo que se recibe es una pareja:

```scala
val capitalDePais = Map("USA" -> "Washington", "COLOMBIA" -> "Bogota")

capitalDePais.map { case (k, v) => (v, k) }
// Map("Washington" -> "USA", "Bogota" -> "COLOMBIA")

for ((pais, capital) <- capitalDePais) yield capital.length
```

El tipo del resultado sigue al de la colección que se recorre: un `for`
sobre un `Set` devuelve un `Set`, y uno sobre un `Map` que produzca parejas
devuelve otro `Map`.

Un `Map` también es una función de sus llaves a sus valores, y aplicado a
una llave que no tiene lanza `NoSuchElementException`. `get` devuelve un
`Option`, `getOrElse` y `withDefaultValue` lo vuelven una función total:

```scala
capitalDePais("US")                          // NoSuchElementException
capitalDePais.get("US")                      // None
capitalDePais.getOrElse("US", "Desconocida") // "Desconocida"
```

## Flujos con `LazyList`

En un `LazyList` la cola no se calcula hasta que alguien la pide. El
constructor perezoso es `#::` (con `::` se obtiene una `List` y la pereza se
pierde), y con él una sucesión puede no tener fin:

```scala
def enterosDesde(n: Int): LazyList[Int] = n #:: enterosDesde(n + 1)

enterosDesde(0)(5)                   // 5
enterosDesde(0).take(3).toList       // List(0, 1, 2)
```

Un `lazy val` retrasa su cálculo hasta el primer uso y guarda el resultado.

## Lo que hay que resolver

Todo va en `app/src/main/scala/taller/Ejercicio.scala`.

### Punto 1: consultas con `for` sobre un índice

```scala
def invertirIndice(indice: Map[String, List[Int]]): Map[Int, List[String]]
def palabrasJuntas(indice: Map[String, List[Int]]): List[(String, String)]
```

Un índice asocia cada palabra con los números de las líneas donde aparece.
Las dos consultas se escriben con expresiones `for`, como las consultas
sobre la base de libros.

```scala
val indice = Map("sol" -> List(1, 3), "luna" -> List(2, 3), "mar" -> List(1))
```

`invertirIndice` le da la vuelta: cada línea con las palabras que contiene,
en orden alfabético. Una pregunta antes de escribirla: si el `for` recorre el
`Map` y produce parejas `(línea, palabra)`, ¿de qué tipo es lo que devuelve,
y qué pasa con dos palabras que están en la misma línea?

`palabrasJuntas` busca los pares de palabras distintas que comparten al menos
una línea. En la base de libros, la consulta de los autores con dos libros
producía cada autor dos veces, una por cada orden de la pareja; aquí
`("sol", "luna")` y `("luna", "sol")` son el mismo par y solo cuenta el que
tiene sus palabras en orden alfabético. Un par que comparte varias líneas
aparece una vez, y la lista se devuelve ordenada.

| Llamada | Resultado |
|---|---|
| `invertirIndice(indice)` | `Map(1 -> List("mar", "sol"), 2 -> List("luna"), 3 -> List("luna", "sol"))` |
| `invertirIndice(Map())` | `Map()` |
| `invertirIndice(Map("sol" -> List(4, 2)))` | `Map(4 -> List("sol"), 2 -> List("sol"))` |
| `palabrasJuntas(indice)` | `List(("luna", "sol"), ("mar", "sol"))` |
| `palabrasJuntas(Map("luna" -> List(1, 2), "mar" -> List(1), "sol" -> List(2)))` | `List(("luna", "mar"), ("luna", "sol"))` |
| `palabrasJuntas(Map("a" -> List(1, 2, 3), "b" -> List(1, 2)))` | `List(("a", "b"))` |
| `palabrasJuntas(Map("a" -> List(1), "b" -> List(2)))` | `List()` |
| `palabrasJuntas(Map("a" -> List(1, 2)))` | `List()` |
| `palabrasJuntas(Map())` | `List()` |

El quinto caso separa dos lecturas del `for`: `luna` acompaña a `mar` y a
`sol`, y las dos parejas tienen que sobrevivir.

### Punto 2: frecuencias con `Map`

```scala
def frecuencias(palabras: List[String]): Map[String, Int]
def agruparPorFrecuencia(freq: Map[String, Int]): Map[Int, List[String]]
def combinarFrecuencias(a: Map[String, Int], b: Map[String, Int]): Map[String, Int]
```

`frecuencias` cuenta cuántas veces aparece cada palabra de la lista.
`agruparPorFrecuencia` agrupa al revés: para cada frecuencia, las palabras
que aparecen exactamente esas veces. `combinarFrecuencias` une dos tablas:
las palabras comunes suman sus conteos y las demás se conservan, de modo que
combinar con la tabla vacía devuelve la otra tabla.

| Llamada | Resultado |
|---|---|
| `frecuencias(List())` | `Map()` |
| `frecuencias(List("a", "b", "c"))` | `Map("a" -> 1, "b" -> 1, "c" -> 1)` |
| `frecuencias(List("hola", "hola", "mundo", "hola"))` | `Map("hola" -> 3, "mundo" -> 1)` |
| `agruparPorFrecuencia(Map())` | `Map()` |
| `agruparPorFrecuencia(Map("a" -> 3, "b" -> 1, "c" -> 1))` | `Map(1 -> List("b", "c"), 3 -> List("a"))` |
| `agruparPorFrecuencia(Map("x" -> 2, "y" -> 2, "z" -> 5))` | `Map(2 -> List("x", "y"), 5 -> List("z"))` |
| `combinarFrecuencias(Map("a" -> 1), Map("b" -> 2))` | `Map("a" -> 1, "b" -> 2)` |
| `combinarFrecuencias(Map("a" -> 2, "b" -> 1), Map("a" -> 3, "c" -> 1))` | `Map("a" -> 5, "b" -> 1, "c" -> 1)` |
| `combinarFrecuencias(Map("x" -> 4, "y" -> 7), Map())` | `Map("x" -> 4, "y" -> 7)` |
| `combinarFrecuencias(Map(), Map("x" -> 4, "y" -> 7))` | `Map("x" -> 4, "y" -> 7)` |

Las pruebas comparan las listas de `agruparPorFrecuencia` como conjuntos: el
orden dentro de cada una queda a su criterio.

### Punto 3: un índice de palabras

```scala
def indicePalabras(lineas: List[String]): Map[String, List[Int]]
def lineasConTodas(indice: Map[String, List[Int]], palabras: List[String]): List[Int]
```

`indicePalabras` construye el índice del punto 1 a partir de unas líneas de
texto. Las líneas se numeran desde 1, las palabras van separadas por
espacios, y cada palabra queda con la lista de líneas donde aparece, sin
repetir una línea y en orden creciente. Una línea vacía cuenta en la
numeración y no aporta palabras.

```scala
val lineas = List("sol y mar", "luna y mar", "sol sol luna")
val ind = indicePalabras(lineas)
```

`lineasConTodas` responde en qué líneas aparecen todas las palabras pedidas.
Con una palabra que no está en el índice no hay respuesta posible, y la
lista es vacía; sin palabras, también. Aquí el `Map` se usa como función, y
una palabra ausente tiene que producir la lista vacía, no la excepción de
llave no encontrada.

| Llamada | Resultado |
|---|---|
| `indicePalabras(lineas)` | `Map("sol" -> List(1, 3), "y" -> List(1, 2), "mar" -> List(1, 2), "luna" -> List(2, 3))` |
| `indicePalabras(List("sol", "", "sol luna"))` | `Map("sol" -> List(1, 3), "luna" -> List(3))` |
| `indicePalabras(List())` | `Map()` |
| `lineasConTodas(ind, List("sol"))` | `List(1, 3)` |
| `lineasConTodas(ind, List("sol", "mar"))` | `List(1)` |
| `lineasConTodas(ind, List("y", "mar"))` | `List(1, 2)` |
| `lineasConTodas(ind, List("luna", "sol"))` | `List(3)` |
| `lineasConTodas(ind, List("sol", "nube"))` | `List()` |
| `lineasConTodas(ind, List("nube"))` | `List()` |
| `lineasConTodas(ind, List())` | `List()` |
| `invertirIndice(indicePalabras(lineas))` | `Map(1 -> List("mar", "sol", "y"), 2 -> List("luna", "mar", "y"), 3 -> List("luna", "sol"))` |

En la tercera línea `sol` aparece dos veces y en el índice figura una sola
vez. La última fila junta los puntos 1 y 3: construir el índice y darle la
vuelta devuelve cada línea con sus palabras.

### Punto 4: flujos con `LazyList`

```scala
def fibonacci(): LazyList[BigInt]
def collatz(n: Int): LazyList[Int]
```

`fibonacci()` es la sucesión de Fibonacci sin fin, `0, 1, 1, 2, 3, 5, 8, …`,
con `BigInt` para que los términos grandes no se desborden. `collatz(n)` es la
sucesión de Collatz desde `n`: de un par sigue su mitad, de un impar sigue el
triple más uno, `n` es el primer elemento y `1` el último. A diferencia de
la anterior, esta sucesión es finita: el flujo termina en `LazyList(1)`, no
en `LazyList.empty`.

| Llamada | Resultado |
|---|---|
| `fibonacci().take(10).toList` | `List(0, 1, 1, 2, 3, 5, 8, 13, 21, 34)` |
| `fibonacci()(19)` | `4181` |
| `fibonacci().take(100).size` | `100` |
| `collatz(1).toList` | `List(1)` |
| `collatz(4).toList` | `List(4, 2, 1)` |
| `collatz(6).toList` | `List(6, 3, 10, 5, 16, 8, 4, 2, 1)` |
| `collatz(27).last` | `1` |
| `collatz(13).head`, `collatz(100).head` | `13`, `100` |

Una de las pruebas toma los veinte primeros términos de `fibonacci()`,
comprueba que son veinte y que cada uno es la suma de los dos anteriores.

### Punto 5: la criba de Eratóstenes

```scala
def enterosDesde(n: Int): LazyList[Int]
def criba(s: LazyList[Int]): LazyList[Int]
lazy val primos: LazyList[Int]
lazy val primosGemelos: LazyList[(Int, Int)]
def primosEntre(a: Int, b: Int): List[Int]
```

`enterosDesde(n)` es el flujo de todos los enteros desde `n`. `criba` recibe
un flujo y deja pasar su cabeza; del resto quita los múltiplos de esa cabeza
y sigue cribando lo que queda. Sobre un flujo finito la criba termina cuando
el flujo se agota, y el flujo vacío se criba a vacío. `primos` es la criba de
los enteros desde 2, declarada como `lazy val`: no se construye hasta la
primera consulta y lo que se calcula queda guardado. `primosGemelos` son los
pares de primos consecutivos que difieren en dos, y `primosEntre(a, b)` los
primos `p` con `a <= p <= b`, como lista; con `a > b` la lista es vacía.

El flujo de primos no termina, así que una consulta que lo recorra buscando
los que cumplen `p <= b`, sin saber en qué momento detenerse, tampoco
termina: `toList` sobre un flujo infinito no vuelve. Hay que cortar el flujo
antes de convertirlo.

| Llamada | Resultado |
|---|---|
| `enterosDesde(2).take(5).toList` | `List(2, 3, 4, 5, 6)` |
| `enterosDesde(-2).take(5).toList` | `List(-2, -1, 0, 1, 2)` |
| `criba(LazyList(2, 3, 4, 5, 6, 7, 8, 9, 10)).toList` | `List(2, 3, 5, 7)` |
| `criba(LazyList(4, 6, 8, 9, 12)).toList` | `List(4, 6, 9)` |
| `criba(LazyList.empty).isEmpty` | `true` |
| `primos.take(10).toList` | `List(2, 3, 5, 7, 11, 13, 17, 19, 23, 29)` |
| `primos(20)` | `73` |
| `primos(99)` | `541` |
| `primosGemelos.take(5).toList` | `List((3, 5), (5, 7), (11, 13), (17, 19), (29, 31))` |
| `primosEntre(1000, 1020)` | `List(1009, 1013, 1019)` |
| `primosEntre(2, 2)` | `List(2)` |
| `primosEntre(-5, 3)` | `List(2, 3)` |
| `primosEntre(20, 30)` | `List(23, 29)` |
| `primosEntre(24, 28)` | `List()` |
| `primosEntre(10, 5)` | `List()` |

El cuarto caso muestra que la criba no pregunta si un número es primo: el 4
pasa porque es la cabeza, el 8 y el 12 se van por ser sus múltiplos, y el 6 y
el 9 pasan porque no son múltiplos de nada que haya pasado antes. Sobre los
enteros desde 2, ese mismo procedimiento produce exactamente los primos.

## Cómo está organizado el proyecto

```
app/src/main/scala/taller/
    App.scala          programa de arranque
    Ejercicio.scala    aquí van los cinco puntos

app/src/test/scala/taller/
    AppSuite.scala        comprueba que el entorno quedó bien
    EjercicioTest.scala   los casos de las cinco tablas
```

Su código va en `main`. Las pruebas viven aparte y no se tocan.

## Cómo se ejecuta

```bash
./gradlew test    # corre las pruebas
```

Las pruebas arrancan en rojo y el trabajo es ponerlas en verde. El informe
completo queda en `app/build/reports/tests/test/index.html`.

## Cómo se trabaja

1. Haga fork de este repositorio.
2. En su fork, abra la pestaña **Actions** y habilítelas. GitHub las deja
   desactivadas en las copias hasta que el dueño lo confirme.
3. Clone, resuelva, haga commit y suba a `main`.
4. Verifique en **Actions** que la última ejecución quedó en verde.

## Restricciones

Este curso trabaja sin estado mutable: nada de `var`, `while`, `return` ni
variables que cambien. El resultado correcto por el camino equivocado no
cuenta como resultado correcto.
