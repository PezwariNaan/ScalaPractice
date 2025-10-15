import scala.io.StdIn._

@main
def lotsOfNumbersWithArray(): Unit =
  var xs: List[Int] = List()
  print("Give me a number: ")
  xs = xs :+ readInt()
  print("Give me a number: ")
  xs = xs :+ readInt()
  print("Give me a number: ")
  xs = xs :+ readInt()
  print("Give me a number: ")
  xs = xs :+ readInt()
  print("Give me a number: ")
  xs = xs :+ readInt()
  print("Give me a number: ")
  xs = xs :+ readInt()
  print("Give me a number: ")
  xs = xs :+ readInt()
  print("Give me a number: ")
  xs = xs :+ readInt()
  print("Give me a number: ")
  xs = xs :+ readInt()
  print("Give me a number: ")
  xs = xs :+ readInt()

  println(xs.reverse)
