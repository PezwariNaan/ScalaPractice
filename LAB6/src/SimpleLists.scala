@main
def simpleLists(): Unit =
  val xs: List[Int] = List(4, 1, 8, 45, 3)
  println(xs)
  println(xs.head)
  println(xs.isEmpty)
  println(xs.tail.isEmpty)

  val xs3: List[Int] = List()
  println(xs3.isEmpty)

  val xs2: List[Int] = xs.reverse

  println(xs.takeRight(3).reverse)
  