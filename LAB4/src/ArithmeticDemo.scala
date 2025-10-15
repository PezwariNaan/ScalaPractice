import scala.math.pow
@main
def arithmeticDemo(): Unit =
  var y: Int = 5
  var z: Int = 5
  println("1 x " + y + " = " + (1 * y))
  println("10 x " + y + " = " + (10 * y))
  println("100 x " + y + " = " + (100 * y))


  println(f"$y + $z = ${y + z}")
  println(f"$y * $z = ${y * z}")
  println(f"$y - $z = ${y - z}")
  println(f"$y^2 + $z^2 = ${pow(y, 2) + pow(z, 2)}")
