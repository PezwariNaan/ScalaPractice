import scala.io.StdIn._

@main
def logicalOperators(): Unit =
  print("True or False: ")
  val x = readBoolean()

  print("True or False: ")
  val y = readBoolean()

  println(f"x AND y: ${x && y}")
  println(f"x OR y: ${x || y}")
  println(f"x AND x: ${x && x}")
  println(f"x OR x: ${x || y}")
  println(f"y AND y: ${y && y}")
  println(f"y OR y: ${y || y}")
