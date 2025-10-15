import scala.io.StdIn._

@main
def inputAndCalc(): Unit =
  print("Give me a numbah: ")
  val n = readInt()
  val sum = (n * n) * ((n +1) * (n + 1)) / 4

  print(f"Sum of cubes 1 to $n is $sum")