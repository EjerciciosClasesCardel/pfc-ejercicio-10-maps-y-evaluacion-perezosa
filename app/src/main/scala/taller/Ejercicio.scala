package taller

class Ejercicio() {

  // Punto 1. Consultas con for sobre un índice de palabras: cada palabra
  // con las líneas donde aparece.

  // Da vuelta al índice: cada línea con las palabras que contiene, en
  // orden alfabético.
  def invertirIndice(indice: Map[String, List[Int]]): Map[Int, List[String]] = {
    Map() // Completar
  }

  // Pares de palabras distintas que comparten al menos una línea. Cada
  // par aparece una vez, con sus palabras en orden alfabético, y la
  // lista queda ordenada.
  def palabrasJuntas(indice: Map[String, List[Int]]): List[(String, String)] = {
    List() // Completar
  }

  // Punto 2. Frecuencias con Map.

  // Cuántas veces aparece cada palabra de la lista.
  def frecuencias(palabras: List[String]): Map[String, Int] = {
    Map() // Completar
  }

  // Para cada frecuencia, las palabras que aparecen exactamente esas
  // veces.
  def agruparPorFrecuencia(freq: Map[String, Int]): Map[Int, List[String]] = {
    Map() // Completar
  }

  // Une dos tablas de frecuencias: las palabras comunes suman sus
  // conteos y las demás se conservan.
  def combinarFrecuencias(a: Map[String, Int], b: Map[String, Int]): Map[String, Int] = {
    Map() // Completar
  }

  // Punto 3. Un índice de palabras y sus consultas.

  // Construye el índice de unas líneas de texto: cada palabra con los
  // números de las líneas donde aparece, contando desde 1, sin repetir
  // una línea y en orden creciente. Las palabras van separadas por
  // espacios; una línea vacía cuenta en la numeración y no aporta palabras.
  def indicePalabras(lineas: List[String]): Map[String, List[Int]] = {
    Map() // Completar
  }

  // Las líneas donde aparecen todas las palabras pedidas. Con una palabra
  // que no está en el índice, o sin palabras, no hay líneas.
  def lineasConTodas(indice: Map[String, List[Int]], palabras: List[String]): List[Int] = {
    List() // Completar
  }

  // Punto 4. Flujos con LazyList.

  // La sucesión de Fibonacci, infinita: 0, 1, 1, 2, 3, 5, 8, ...
  def fibonacci(): LazyList[BigInt] = {
    LazyList() // Completar
  }

  // La sucesión de Collatz desde n: n es el primer elemento y 1 el último.
  // De un par sigue su mitad; de un impar sigue el triple más uno.
  def collatz(n: Int): LazyList[Int] = {
    LazyList() // Completar
  }

  // Punto 5. La criba de Eratóstenes.

  // Todos los enteros desde n, sin fin.
  def enterosDesde(n: Int): LazyList[Int] = {
    LazyList() // Completar
  }

  // La criba: la cabeza del flujo pasa, y del resto se quitan sus
  // múltiplos antes de seguir cribando. Un flujo vacío se criba a vacío.
  def criba(s: LazyList[Int]): LazyList[Int] = {
    LazyList() // Completar
  }

  // El flujo infinito de los primos, cribando los enteros desde 2.
  lazy val primos: LazyList[Int] = {
    LazyList() // Completar
  }

  // Los pares de primos consecutivos que difieren en dos: (3, 5), (5, 7),
  // (11, 13), ...
  lazy val primosGemelos: LazyList[(Int, Int)] = {
    LazyList() // Completar
  }

  // Los primos p con a <= p <= b, como lista. Con a > b la lista es vacía.
  def primosEntre(a: Int, b: Int): List[Int] = {
    List() // Completar
  }
}
