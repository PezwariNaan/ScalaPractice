@main
def challenge7(): Unit =
  var fibs: Array[Int] = new Array[Int](48)
  fibs(0) = 1
  fibs(1) = 1

  for (i <- 1 until fibs.length - 1) {
    fibs(i + 1) = fibs(i - 1) + fibs(i)
  }

  print(fibs.mkString(" "))
