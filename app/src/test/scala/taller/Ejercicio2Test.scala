package taller

import org.scalatest.funsuite.AnyFunSuite
import org.junit.runner.RunWith
import org.scalatestplus.junit.JUnitRunner

@RunWith(classOf[JUnitRunner])
class Ejercicio2Test extends AnyFunSuite {
  val obj = new Ejercicio2()

  // -------------------------------------------------------------------
  // fibonacci
  // -------------------------------------------------------------------

  test("fibonacci: primeros 10 términos son 1,1,2,3,5,8,13,21,34,55") {
    val esperado = List(1, 1, 2, 3, 5, 8, 13, 21, 34, 55).map(BigInt(_))
    assert(obj.fibonacci().take(10).toList == esperado)
  }

  test("fibonacci: elemento en índice 19 es 6765") {
    assert(obj.fibonacci()(19) == BigInt(6765))
  }

  test("fibonacci: la secuencia es infinita (puede tomar 100 elementos)") {
    assert(obj.fibonacci().take(100).size == 100)
  }

  test("fibonacci: cada término es la suma de los dos anteriores") {
    val fib = obj.fibonacci().take(20).toList
    // Verifica la propiedad f(n) == f(n-1) + f(n-2) para n >= 2
    assert(fib.sliding(3).forall { case List(a, b, c) => c == a + b; case _ => true })
  }

  // -------------------------------------------------------------------
  // collatz
  // -------------------------------------------------------------------

  test("collatz(1) = List(1)") {
    assert(obj.collatz(1).toList == List(1))
  }

  test("collatz(4) = List(4, 2, 1)") {
    assert(obj.collatz(4).toList == List(4, 2, 1))
  }

  test("collatz(6) = List(6, 3, 10, 5, 16, 8, 4, 2, 1)") {
    assert(obj.collatz(6).toList == List(6, 3, 10, 5, 16, 8, 4, 2, 1))
  }

  test("collatz: toda secuencia termina en 1") {
    assert(obj.collatz(27).last == 1)
  }

  test("collatz: el primer elemento es siempre n") {
    assert(obj.collatz(13).head == 13)
    assert(obj.collatz(100).head == 100)
  }
}
