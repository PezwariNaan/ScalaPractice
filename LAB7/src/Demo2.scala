@main
def demo2(): Unit =
  var x = 40
  if (x == 10)
    println("Value of X is 10")
  else if (x == 20)
    println("Value of X is 20")
  else if (x == 30)
    println("Value of X is 30")
  else {
    println("This is the final statement")
    println("All previous statements evaluated to false :(")
  }