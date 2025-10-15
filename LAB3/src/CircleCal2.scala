@main
def circle2(): Unit =
  val diameter: Float = 25
  val pi: Float = 3.141592653589793
  val circumference: Float = diameter * pi

  println(f"Circumference: $circumference%.2f")
