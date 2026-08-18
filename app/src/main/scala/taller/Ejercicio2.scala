package taller

class Ejercicio2 {

  // Genera la secuencia de Fibonacci perezosamente: 1, 1, 2, 3, 5, 8, ...
  // Definir una función auxiliar fibDesde(a, b) que construya la LazyList
  // con cabeza concreta y cola perezosa:
  //   fibDesde(a, b) = a #:: fibDesde(b, a + b)
  // Llamar fibDesde(BigInt(1), BigInt(1)) como punto de entrada.
  def fibonacci(): LazyList[BigInt] = ???

  // Genera la secuencia de Collatz desde n (incluye n y termina en 1):
  //   si n == 1 → LazyList(1)          (caso base: flujo de un elemento)
  //   si n es par  → n #:: collatz(n / 2)
  //   si n es impar → n #:: collatz(3 * n + 1)
  // Usar #:: con recursión condicional; NO es una secuencia infinita.
  def collatz(n: Int): LazyList[Int] = ???
}
