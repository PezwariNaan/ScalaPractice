import scala.io.StdIn._

@main
def loops4(): Unit =
  var outer = 1
  var inner = 1
  print("How many units for the base of the triangle? ")
  var base: Int = readInt()
  while (outer <= base) {
    inner = 1
    while (inner <= outer) {
      print("*")
      inner += 1
    }
    println()
    outer += 1
  }
