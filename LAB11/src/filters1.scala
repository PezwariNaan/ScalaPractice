object filters1 {
  def main(args: Array[String]): Unit = {
    val numbers = List.range(1, 10)
    val evenNumbers = numbers.filter(_ % 2 == 0)
    val oddNumbers = numbers.filterNot(_ % 2 == 0)
    println(numbers)
    println(evenNumbers)
    println(oddNumbers)
  }
}