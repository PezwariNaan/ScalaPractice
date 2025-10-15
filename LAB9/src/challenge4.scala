import scala.util.Random

@main
def challenge4(): Unit = {
  val arr: Array[Int] = Array.fill(10)(Random.nextInt(100))
  val total: Int = arr.sum
  println(arr.mkString(" "))
  println(total)
}