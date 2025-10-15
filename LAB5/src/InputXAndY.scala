import scala.io.StdIn._

@main
def inputting(): Unit =
  print("Give me a numbah: ")
  val x = readInt()

  print("Give me another one: ")
  val y = readInt()

  println(f"You gave me $x and $y")

  println(f"$x + $y = ${x + y}")
  println(f"$x * $y = ${x * y}")
