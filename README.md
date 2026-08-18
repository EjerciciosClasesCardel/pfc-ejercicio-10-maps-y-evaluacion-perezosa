# Clase 10 — Maps y evaluación perezosa

Fundamentos de Programación Funcional y Concurrente
Escuela de Ingeniería de Sistemas y Computación, Universidad del Valle
Carlos Andrés Delgado Saavedra

Dos maneras de que una estructura trabaje por uno: un mapa que asocia y
consulta sin recorrer, y un flujo que solo calcula lo que alguien pide.

## Ejercicio 1: Análisis de frecuencias con `Map`

Modificar `Ejercicio1.scala` para implementar las tres funciones siguientes.

### `frecuencias`

```scala
def frecuencias(palabras: List[String]): Map[String, Int]
```

Dado una lista de palabras, construye un `Map` que asocia cada palabra con el
número de veces que aparece. Lista vacía → mapa vacío.

Ejemplo:
```scala
val obj = new Ejercicio1()
obj.frecuencias(List("hola", "hola", "mundo", "hola"))
// Map("hola" -> 3, "mundo" -> 1)
```

**Pista:** usar `foldLeft` con acumulador `Map[String, Int]()`. Para incrementar
el conteo de una clave `k`: `acc.updated(k, acc.getOrElse(k, 0) + 1)`.

---

### `agruparPorFrecuencia`

```scala
def agruparPorFrecuencia(freq: Map[String, Int]): Map[Int, List[String]]
```

Invierte el mapa de frecuencias: para cada valor de frecuencia `f`, produce la
lista de palabras que aparecen exactamente `f` veces.

Ejemplo:
```scala
obj.agruparPorFrecuencia(Map("a" -> 3, "b" -> 1, "c" -> 1))
// Map(3 -> List("a"), 1 -> List("b", "c"))  (orden de la lista puede variar)
```

**Pista:** usar `foldLeft` con reconocimiento de patrones `case (acc, (k, v))`,
o bien `groupBy(_._2).map { case (f, pares) => (f, pares.keys.toList) }`.

---

### `combinarFrecuencias`

```scala
def combinarFrecuencias(a: Map[String, Int], b: Map[String, Int]): Map[String, Int]
```

Combina dos mapas de frecuencias: las claves exclusivas de cada mapa se conservan;
las comunes suman sus conteos.

Ejemplo:
```scala
obj.combinarFrecuencias(Map("a" -> 2, "b" -> 1), Map("a" -> 3, "c" -> 1))
// Map("a" -> 5, "b" -> 1, "c" -> 1)
```

**Pista:** usar `foldLeft` sobre uno de los mapas para ir actualizando el otro.

---

## Ejercicio 2: Secuencias perezosas con `LazyList`

Modificar `Ejercicio2.scala` para implementar las dos funciones siguientes.

### `fibonacci`

```scala
def fibonacci(): LazyList[BigInt]
```

Genera la secuencia de Fibonacci de forma perezosa e infinita:
`1, 1, 2, 3, 5, 8, 13, 21, 34, 55, ...`

Ejemplo:
```scala
val obj = new Ejercicio2()
obj.fibonacci().take(10).toList
// List(1, 1, 2, 3, 5, 8, 13, 21, 34, 55)  (como BigInt)

obj.fibonacci()(19)
// BigInt(6765)
```

**Pista:** definir una función auxiliar interna
`fibDesde(a: BigInt, b: BigInt): LazyList[BigInt] = a #:: fibDesde(b, a + b)`
y llamarla con `fibDesde(BigInt(1), BigInt(1))`.

---

### `collatz`

```scala
def collatz(n: Int): LazyList[Int]
```

Genera la secuencia de Collatz desde `n`. La secuencia incluye `n` como
primer elemento y termina cuando llega a `1`:
- `n == 1` → `LazyList(1)` (caso base, flujo con un solo elemento)
- `n` par  → `n #:: collatz(n / 2)`
- `n` impar → `n #:: collatz(3 * n + 1)`

Ejemplo:
```scala
obj.collatz(6).toList
// List(6, 3, 10, 5, 16, 8, 4, 2, 1)
```

**Nota:** a diferencia de `fibonacci`, esta secuencia es **finita**. El flujo
termina con `LazyList(1)`, no con `LazyList.empty`, de modo que el `1` siempre
aparece como último elemento.

---

## Compilar y ejecutar pruebas

```bash
./gradlew build          # compila y corre todos los tests
./gradlew test           # solo tests
./gradlew test --tests taller.Ejercicio1Test   # solo Ejercicio 1
./gradlew test --tests taller.Ejercicio2Test   # solo Ejercicio 2
```

## Cómo se ejecuta

```bash
./gradlew test    # corre las pruebas
./gradlew test --tests taller.Ejercicio1Test   # solo el ejercicio 1
./gradlew test --tests taller.Ejercicio2Test   # solo el ejercicio 2
```

Las pruebas arrancan en rojo y su trabajo es ponerlas en verde. El informe
completo queda en `app/build/reports/tests/test/index.html`.

No edite `build.gradle`, `settings.gradle`, `gradlew` ni lo que hay bajo
`.github/`.

## Cómo se entrega

1. Haga fork de este repositorio.
2. En su fork, abra la pestaña **Actions** y habilítelas. GitHub las deja
   desactivadas en las copias hasta que el dueño lo confirme.
3. Clone, resuelva, haga commit y suba a `main`.
4. En la tarea de la sesión en el campus, pegue la dirección de su fork y el
   hash del último commit, que sale con `git rev-parse HEAD`.

La calificación se hace sobre el commit reportado, no sobre lo que esté en el
fork el día de la revisión.

## Restricciones

Este curso trabaja sin estado mutable. Usar `var`, `while`, `return` o
cualquier variable que cambie deja la nota en 3.0 como máximo, aunque todas
las pruebas pasen.
