import scala.util.Random._
object filters7 {
  def main(args: Array[String]): Unit = {
    val numbers = List.range(1, 10)
    val randomNumbers = List.fill(10)(nextInt(100))
    val sortedNumbers = numbers.filter(_ % 2 == 0).sortWith(_ < _)
    val sortedRandomNumbers = randomNumbers.sorted
    println("numbers list is: " + numbers)
    println("random numbers list is: " + randomNumbers)
    println("sorted even decreasing numbers list is: " + sortedNumbers)
    println("sorted random numbers list is: " + sortedRandomNumbers)
  }
}