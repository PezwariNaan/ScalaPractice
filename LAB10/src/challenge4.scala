import scala.util.Random

@main
def challenge4(): Unit =
  val rando_list: List[Int] = List.fill(100)(Random.nextInt(101))
  println("Random values: " + rando_list)

  println("Random values: " + rando_list.reverse)
  rando_list.foreach(println(_))
  print(rando_list.sum)