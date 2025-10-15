import scala.util.Sorting._
object filters6 {
  def main(args: Array[String]): Unit = {
    val fruits = Array("cherry", "durian", "mango", "apple",
      "banana")
    print("Fruit array before sorting: ")
    fruits.foreach(fruit => print(fruit + ", "))
    println()
    quickSort(fruits)
    print("Fruit array after sorting: ")
    fruits.foreach(fruit => print(fruit + ", "))
  }
}