object tuple1 {
  def main(args: Array[String]): Unit = {
    val tup = (8, 4, 2, 1)
    val sum = tup._1 + tup._2 + tup._3 + tup._4
    println("Sum of elements: " + sum)
    // tup._4 = 12;
  }
}