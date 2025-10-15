import scala.util.Random._

@main
def challenge3(): Unit =
  val arr: Array[Int] = Array.fill(20)(nextInt(100))
  println(arr.mkString(" "))
  println(arr.filter(_ % 2 == 0).sorted.mkString(" "))