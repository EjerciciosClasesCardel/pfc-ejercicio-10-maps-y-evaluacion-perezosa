package taller

import org.scalatest.funsuite.AnyFunSuite
import org.junit.runner.RunWith
import org.scalatestplus.junit.JUnitRunner

@RunWith(classOf[JUnitRunner])
class Ejercicio1Test extends AnyFunSuite {
  val obj = new Ejercicio1()

  // -------------------------------------------------------------------
  // frecuencias
  // -------------------------------------------------------------------

  test("frecuencias: lista vacía produce mapa vacío") {
    assert(obj.frecuencias(List()) == Map())
  }

  test("frecuencias: palabras sin repetición tienen frecuencia 1") {
    assert(obj.frecuencias(List("a", "b", "c")) == Map("a" -> 1, "b" -> 1, "c" -> 1))
  }

  test("frecuencias: cuenta correctamente con repeticiones") {
    assert(obj.frecuencias(List("hola", "hola", "mundo", "hola")) ==
      Map("hola" -> 3, "mundo" -> 1))
  }

  // -------------------------------------------------------------------
  // agruparPorFrecuencia
  // -------------------------------------------------------------------

  test("agruparPorFrecuencia: mapa vacío produce mapa vacío") {
    assert(obj.agruparPorFrecuencia(Map()) == Map())
  }

  test("agruparPorFrecuencia: agrupa palabras con la misma frecuencia") {
    val freq = Map("a" -> 3, "b" -> 1, "c" -> 1)
    val result = obj.agruparPorFrecuencia(freq)
    assert(result(3).toSet == Set("a"))
    assert(result(1).toSet == Set("b", "c"))
  }

  test("agruparPorFrecuencia: cada frecuencia es una clave del resultado") {
    val freq = Map("x" -> 2, "y" -> 2, "z" -> 5)
    val result = obj.agruparPorFrecuencia(freq)
    assert(result.keySet == Set(2, 5))
    assert(result(2).toSet == Set("x", "y"))
    assert(result(5).toSet == Set("z"))
  }

  // -------------------------------------------------------------------
  // combinarFrecuencias
  // -------------------------------------------------------------------

  test("combinarFrecuencias: mapas sin claves comunes se unen") {
    assert(obj.combinarFrecuencias(Map("a" -> 1), Map("b" -> 2)) ==
      Map("a" -> 1, "b" -> 2))
  }

  test("combinarFrecuencias: claves comunes se suman") {
    assert(obj.combinarFrecuencias(
      Map("a" -> 2, "b" -> 1),
      Map("a" -> 3, "c" -> 1)) ==
      Map("a" -> 5, "b" -> 1, "c" -> 1))
  }

  test("combinarFrecuencias: combinar con mapa vacío es identidad") {
    val m = Map("x" -> 4, "y" -> 7)
    assert(obj.combinarFrecuencias(m, Map()) == m)
    assert(obj.combinarFrecuencias(Map(), m) == m)
  }
}
