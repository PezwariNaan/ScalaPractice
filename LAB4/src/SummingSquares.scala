@main
def summingSquares(): Unit =
  val N: Int = 4
  val sumSq = N * (N  + 1) * (2 * N + 1) / 6
  println(f"$N * ($N + 1) * (2 * $N + 1) / 6 = $sumSq")