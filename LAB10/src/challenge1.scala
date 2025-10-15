@main
def challenge1(): Unit =
  val my_map: Map[String, String | Int] = Map(
    "Fav Colour" -> "Purple",
    "Fav Day" -> "Tuesday",
    "Fav Sport" -> "Climbing",
    "Fav Food" -> "Sushi",
    "Age" -> 420
  )

  my_map.keys.foreach(println(_))
  println()
  my_map.foreach((a, b) => println(f"key: $a, value: $b"))

