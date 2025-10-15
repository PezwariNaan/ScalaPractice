@main
def MathsFun3(): Unit = {
  println(dbl(5))
  println((1 to 10) map (x => x + 2))
  println((1 to 10) map (x => x + 1) map (x => x * 2))
  println((1 to 10) map (x => x * x) map (x => x + 1) map (x => x * 2))
}