import scala.io.StdIn._

@main
def triangle(): Unit =
  print("Base Size: ")
  val base: Int = readInt()

  var col: Int = base
  while (col > 0) {
    var row: Int = 1
    while (row < base) {
      if (row > col) {
        print("*")
      } else {
        print(" ")
      }
      row += 1
    }
    col -= 1
    println()
  }
