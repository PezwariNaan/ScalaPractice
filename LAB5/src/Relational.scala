import scala.io.StdIn._

@main
def relational(): Unit =
  print("Give me a numbah: ")
  val x = readInt()
  print("Give me another one: ")
  val y = readInt()

  println(f"$x < $y is ${x < y}")
  println(f"$x > $y is ${x > y}")
  println(f"$x <= $y is ${x <= y}")
  println(f"$x >= $y is ${x >= y}")
  println(f"$x == $y is ${x == y}")
  println(f"$x != $y is ${x != y}")
