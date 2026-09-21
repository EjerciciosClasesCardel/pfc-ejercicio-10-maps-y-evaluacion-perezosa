package taller

import org.scalatest.funsuite.AnyFunSuite
import org.junit.runner.RunWith
import org.scalatestplus.junit.JUnitRunner

@RunWith(classOf[JUnitRunner])
class EjercicioTest extends AnyFunSuite {
  val objEjer = new Ejercicio()

  val indice: Map[String, List[Int]] = Map(
    "sol" -> List(1, 3),
    "luna" -> List(2, 3),
    "mar" -> List(1)
  )

  val lineas: List[String] = List("sol y mar", "luna y mar", "sol sol luna")

  // Punto 1: invertirIndice y palabrasJuntas

  test("invertirIndice pone cada línea con sus palabras en orden alfabético") {
    assert(objEjer.invertirIndice(indice) ==
      Map(1 -> List("mar", "sol"), 2 -> List("luna"), 3 -> List("luna", "sol")))
  }

  test("invertirIndice con un índice vacío y con una sola palabra") {
    assert(objEjer.invertirIndice(Map()) == Map())
    assert(objEjer.invertirIndice(Map("sol" -> List(4, 2))) ==
      Map(4 -> List("sol"), 2 -> List("sol")))
  }

  test("palabrasJuntas da cada par una vez y en orden alfabético") {
    assert(objEjer.palabrasJuntas(indice) == List(("luna", "sol"), ("mar", "sol")))
  }

  test("palabrasJuntas con una palabra que acompaña a dos distintas") {
    val ind = Map("luna" -> List(1, 2), "mar" -> List(1), "sol" -> List(2))
    assert(objEjer.palabrasJuntas(ind) == List(("luna", "mar"), ("luna", "sol")))
  }

  test("palabrasJuntas no repite un par que comparte varias líneas") {
    assert(objEjer.palabrasJuntas(Map("a" -> List(1, 2, 3), "b" -> List(1, 2))) ==
      List(("a", "b")))
    assert(objEjer.palabrasJuntas(Map("a" -> List(1), "b" -> List(2))) == List())
    assert(objEjer.palabrasJuntas(Map("a" -> List(1, 2))) == List())
    assert(objEjer.palabrasJuntas(Map()) == List())
  }

  // Punto 2: frecuencias, agruparPorFrecuencia y combinarFrecuencias

  test("frecuencias con una lista vacía y con palabras sin repetición") {
    assert(objEjer.frecuencias(List()) == Map())
    assert(objEjer.frecuencias(List("a", "b", "c")) == Map("a" -> 1, "b" -> 1, "c" -> 1))
  }

  test("frecuencias: cuenta correctamente con repeticiones") {
    assert(objEjer.frecuencias(List("hola", "hola", "mundo", "hola")) ==
      Map("hola" -> 3, "mundo" -> 1))
  }

  test("agruparPorFrecuencia con un mapa vacío y con palabras de igual frecuencia") {
    assert(objEjer.agruparPorFrecuencia(Map()) == Map())
    val freq = Map("a" -> 3, "b" -> 1, "c" -> 1)
    val result = objEjer.agruparPorFrecuencia(freq)
    assert(result(3).toSet == Set("a"))
    assert(result(1).toSet == Set("b", "c"))
  }

  test("agruparPorFrecuencia: cada frecuencia es una clave del resultado") {
    val freq = Map("x" -> 2, "y" -> 2, "z" -> 5)
    val result = objEjer.agruparPorFrecuencia(freq)
    assert(result.keySet == Set(2, 5))
    assert(result(2).toSet == Set("x", "y"))
    assert(result(5).toSet == Set("z"))
  }

  test("combinarFrecuencias: mapas sin claves comunes se unen") {
    assert(objEjer.combinarFrecuencias(Map("a" -> 1), Map("b" -> 2)) ==
      Map("a" -> 1, "b" -> 2))
  }

  test("combinarFrecuencias: claves comunes se suman") {
    assert(objEjer.combinarFrecuencias(
      Map("a" -> 2, "b" -> 1),
      Map("a" -> 3, "c" -> 1)) ==
      Map("a" -> 5, "b" -> 1, "c" -> 1))
  }

  test("combinarFrecuencias: combinar con mapa vacío es identidad") {
    val m = Map("x" -> 4, "y" -> 7)
    assert(objEjer.combinarFrecuencias(m, Map()) == m)
    assert(objEjer.combinarFrecuencias(Map(), m) == m)
  }

  // Punto 3: indicePalabras y lineasConTodas

  test("indicePalabras numera las líneas desde 1 y no repite una línea") {
    assert(objEjer.indicePalabras(lineas) ==
      Map("sol" -> List(1, 3), "y" -> List(1, 2), "mar" -> List(1, 2), "luna" -> List(2, 3)))
  }

  test("indicePalabras con una línea vacía cuenta la línea y no aporta palabras") {
    assert(objEjer.indicePalabras(List("sol", "", "sol luna")) ==
      Map("sol" -> List(1, 3), "luna" -> List(3)))
    assert(objEjer.indicePalabras(List()) == Map())
  }

  test("lineasConTodas con una palabra y con dos") {
    val ind = objEjer.indicePalabras(lineas)
    assert(objEjer.lineasConTodas(ind, List("sol")) == List(1, 3))
    assert(objEjer.lineasConTodas(ind, List("sol", "mar")) == List(1))
    assert(objEjer.lineasConTodas(ind, List("y", "mar")) == List(1, 2))
  }

  test("lineasConTodas con una palabra ausente y sin palabras") {
    val ind = objEjer.indicePalabras(lineas)
    assert(objEjer.lineasConTodas(ind, List("luna", "sol")) == List(3))
    assert(objEjer.lineasConTodas(ind, List("sol", "nube")) == List())
    assert(objEjer.lineasConTodas(ind, List("nube")) == List())
    assert(objEjer.lineasConTodas(ind, List()) == List())
  }

  test("invertir el índice de unas líneas devuelve sus palabras ordenadas") {
    assert(objEjer.invertirIndice(objEjer.indicePalabras(lineas)) ==
      Map(1 -> List("mar", "sol", "y"), 2 -> List("luna", "mar", "y"), 3 -> List("luna", "sol")))
  }

  // Punto 4: fibonacci y collatz

  test("fibonacci: los primeros diez términos son 0, 1, 1, 2, 3, 5, 8, 13, 21, 34") {
    val esperado = List(0, 1, 1, 2, 3, 5, 8, 13, 21, 34).map(BigInt(_))
    assert(objEjer.fibonacci().take(10).toList == esperado)
  }

  test("fibonacci: el término de índice 19 es 4181") {
    assert(objEjer.fibonacci()(19) == BigInt(4181))
  }

  test("fibonacci: la secuencia es infinita (puede tomar 100 elementos)") {
    assert(objEjer.fibonacci().take(100).size == 100)
  }

  test("fibonacci: cada término es la suma de los dos anteriores") {
    val fib = objEjer.fibonacci().take(20).toList
    assert(fib.size == 20)
    assert(fib.sliding(3).forall { case List(a, b, c) => c == a + b; case _ => true })
  }

  test("collatz desde 1 es solo el 1") {
    assert(objEjer.collatz(1).toList == List(1))
  }

  test("collatz desde un par baja por mitades") {
    assert(objEjer.collatz(4).toList == List(4, 2, 1))
  }

  test("collatz desde 6 recorre nueve términos") {
    assert(objEjer.collatz(6).toList == List(6, 3, 10, 5, 16, 8, 4, 2, 1))
  }

  test("collatz: toda secuencia termina en 1") {
    assert(objEjer.collatz(27).last == 1)
  }

  test("collatz: el primer elemento es siempre n") {
    assert(objEjer.collatz(13).head == 13)
    assert(objEjer.collatz(100).head == 100)
  }

  // Punto 5: enterosDesde, criba, primos, primosGemelos y primosEntre

  test("enterosDesde produce los enteros desde n, también negativos") {
    assert(objEjer.enterosDesde(2).take(5).toList == List(2, 3, 4, 5, 6))
    assert(objEjer.enterosDesde(-2).take(5).toList == List(-2, -1, 0, 1, 2))
  }

  test("criba sobre un flujo finito termina cuando el flujo se agota") {
    assert(objEjer.criba(LazyList(2, 3, 4, 5, 6, 7, 8, 9, 10)).toList == List(2, 3, 5, 7))
    assert(objEjer.criba(LazyList.empty).isEmpty)
  }

  test("criba conserva lo que no es múltiplo de una cabeza anterior") {
    assert(objEjer.criba(LazyList(4, 6, 8, 9, 12)).toList == List(4, 6, 9))
  }

  test("primos es el flujo infinito de los primos") {
    assert(objEjer.primos.take(10).toList == List(2, 3, 5, 7, 11, 13, 17, 19, 23, 29))
    assert(objEjer.primos(20) == 73)
    assert(objEjer.primos(99) == 541)
  }

  test("primosGemelos son los pares de primos que difieren en dos") {
    assert(objEjer.primosGemelos.take(5).toList ==
      List((3, 5), (5, 7), (11, 13), (17, 19), (29, 31)))
  }

  test("primosEntre recorta el flujo a un rango cerrado") {
    assert(objEjer.primosEntre(1000, 1020) == List(1009, 1013, 1019))
    assert(objEjer.primosEntre(2, 2) == List(2))
    assert(objEjer.primosEntre(-5, 3) == List(2, 3))
  }

  test("primosEntre con un rango sin primos y con un rango vacío") {
    assert(objEjer.primosEntre(20, 30) == List(23, 29))
    assert(objEjer.primosEntre(24, 28) == List())
    assert(objEjer.primosEntre(10, 5) == List())
  }
}
