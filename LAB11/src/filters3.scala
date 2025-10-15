import scala.collection.mutable._
object filters3 {
  def main(args: Array[String]): Unit = {
    val fruits = ArrayBuffer("pear", "mango", "apple", "ba-nana")
    val fruitsUpper = for (lcv <- fruits) yield lcv.toUpperCase
    println(fruits);
    println(fruitsUpper);
  }
}