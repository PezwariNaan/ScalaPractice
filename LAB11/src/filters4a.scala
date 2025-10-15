object filters4a {
  def main(args: Array[String]): Unit = {
    val cars = List("Mercedes", "Porsche", "Tesla", "Mase-rati")
    val carModelList = for {
      carModel <- cars
      if carModel.startsWith("M")
    } yield carModel
    println(carModelList)
  }
}