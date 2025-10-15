
def add(x: Int)(y: Int): Int = x + y
def div(x: Int)(y: Int): Int = x / y
val sub: Int => Int => Int = x => y=> x - y
val mul: Int => Int => Int = x => y => x + y
val mod: Int => Int => Int = x => y => x %  y

@main
def curry1(): Unit = {
  println(add(5)(10))
  println(add(10)(5))
//  println(add(10))
  println((1 to 10).map(add(5)))
}
