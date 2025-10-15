@main
def challenge1(): Unit =
  var arr: Array[Int] = new Array[Int](10)

  for (i <- arr.indices) {
    arr(i) = 0
  }

  arr.foreach(print(_))