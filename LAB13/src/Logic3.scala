
val WIDTH = 50
val HEIGHT = 80

def renderTable(): Unit = {
  for (i <- 0 to WIDTH) {
    if (i == 0 || i == WIDTH)
      print("|")
    else
      print("_")
  }
}

def and(a: Int, b: Int): Int = {
  a
}

def or(a: Int, b: Int): Int = {
  b
}

def not(a: Int, b: Int): Int = {
  a
}

@main
def Logic3(): Unit = {
  renderTable()
}