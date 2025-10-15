import scala.runtime.IntRef

@main
def challenge6(): Unit =
  val my_map: Map[String, String | Int] = Map(
    "Fav Colour" -> "Purple",
    "Fav Day" -> "Tuesday",
    "Fav Sport" -> "Climbing",
    "Fav Food" -> "Sushi",
    "Age" -> 420
  )

  val my_tup = (
    ("Fav Colour", "Purple"),
    ("Fav Day", "Tuesday"),
    ("Fav Sport", "Climbing"),
    ("Fav Food", "Sushi"),
    ("Age", 420)
  )
