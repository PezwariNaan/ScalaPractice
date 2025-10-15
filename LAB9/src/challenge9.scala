@main
def challenge10(): Unit = {
  var lottery = Array(23, 16, 18, 19, 26, 13, 22, 20, 14, 22, 18, 21, 15, 17, 24, 15, 18, 20, 13, 14, 20, 18, 22, 20, 16, 19, 11, 20, 16, 28, 22, 20, 15, 17, 17, 21, 21, 19, 20, 14, 22, 25, 19, 17, 26, 18, 20, 23, 12)

  for (i <- lottery.indices) {
    print(f"$i%3d")
    print(f" (${lottery(i)} |")
    for (j <- 0 until lottery(i)) {
      print("_")
    }
    print('|')
    println()
  }
}
