@main
def circle(): Unit =
  val diameter: Float = 25
  val pi: Float = 3.141592653589793

  // pi * d
  println(f"Circumference: ${diameter * pi}%.2f")
