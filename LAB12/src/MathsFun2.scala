
def decr(x: Int): Int = x - 1
val sqr: Int => Int = x => x * x
val dbl: Int => Int = x => x * 2

@main
def MathsFun2(): Unit = {
  println(dbl(5))
  println((1 to 10) map dbl)
  println((1 to 10) map incr map dbl)
  println((1 to 10) map sqr map incr map dbl)
}