@main
def loops(): Unit =
  var lcv: Int = 10
  while (lcv < 20) {
    println("Value of lcv is " + lcv)
    lcv += 1
  }