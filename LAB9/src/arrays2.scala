object arrays2 {
  def main(args: Array[String]): Unit = {
    var priceList = Array(2.5, 5.6, 1.8, 4.9, 3.7)
    for (price <- priceList.indices) {
      println(priceList(price))
    }
    println()
    for (price <- priceList) {
      println(price)
    }

    println()
    var total = 0.0
    for (lcv <- priceList.indices) {
      total += priceList(lcv)
    }
    println("Total is " + total)

    print(priceList.sum)

    println()

    var maxPrice = priceList(0);
    var priceLength = priceList.length
    for (lcv <- 1 until priceLength) {
      if (priceList(lcv) > maxPrice)
        maxPrice = priceList(lcv);
    }
    println("The maximum price is " + maxPrice);
    var avgPrice = total / priceLength
    println("Average price is " + avgPrice)

    println()

    print(priceList.min)
  }
}