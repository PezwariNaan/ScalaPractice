object filters4 {
  def main(args: Array[String]): Unit = {
    val cars = List("Mercedes", "Porsche", "Tesla", "Mase-rati")
    for (carModel <- cars) {
       {
        if (carModel.startsWith("M"))
          println(carModel)
      }
    }
  }
}