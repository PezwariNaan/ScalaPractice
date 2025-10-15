import scala.math._
import scala.io.StdIn._

@main
def challenge4(): Unit =
  print("Enter a value: ")
  val value: Int = readInt()

  var boolArray: Array[Boolean] = Array.fill(value + 1)(true)

  boolArray(0) = false
  boolArray(1) = false

  val limit: Int = sqrt(value).toInt

  for (i <- 2 to limit if boolArray(i)) {
    for (j <- i * i to value by i) {
      boolArray(j) = false
    }
  }

  for (i <- 2 to value if boolArray(i)) {
    print(f"$i ")
  }
