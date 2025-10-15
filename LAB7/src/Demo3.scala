@main
def demo3(): Unit =
  val x = 30
  val y = 10
  val z = 40

  if (x == 30) {
    if (y == 10 && z != 40)
      print("X = 30 and Y = 10")
    else if (y == 20 && z != 40)
      print("X = 30 and Y = 20")
    else if (z == 40)
      print("X = 30 and Z = 40")
  }