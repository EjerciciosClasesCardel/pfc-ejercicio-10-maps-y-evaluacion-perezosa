package taller

class Ejercicio1 {

  // Construye un Map[palabra, cantidad] contando cuántas veces aparece
  // cada String en la lista.
  // Usar foldLeft: el acumulador es el Map en construcción; para cada
  // palabra, incrementar su cuenta actual (getOrElse(p, 0) + 1).
  def frecuencias(palabras: List[String]): Map[String, Int] = ???

  // Invierte el mapa de frecuencias: para cada frecuencia f devuelve la
  // lista de palabras que aparecen exactamente f veces.
  // Usar foldLeft con reconocimiento de patrones sobre (clave, valor)
  // o equivalentemente groupBy + map { case (k, vs) => ... }
  def agruparPorFrecuencia(freq: Map[String, Int]): Map[Int, List[String]] = ???

  // Combina dos mapas de frecuencias sumando los conteos de claves
  // que aparecen en ambos y conservando las que son exclusivas de cada uno.
  // Usar foldLeft sobre uno de los mapas para ir actualizando el otro.
  def combinarFrecuencias(a: Map[String, Int],
                          b: Map[String, Int]): Map[String, Int] = ???
}
