
def incr(x: Int): Int = x + 1

val incrV2: Int => Int = x => x + 1

@main
def MathsFun1(): Unit = {
  println(incr(5))
  println((1 to 10) map incr)
  println((1 to 10) map incr map incrV2)
}