@main
def challenge3(): Unit =
  val months: Array[String] = Array("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
  val sales: Array[Int] = Array(100, 90, 120, 15, 160, 170, 170, 120, 140, 100, 100, 90)

  val combined: Map[String, Int] = months.zip(sales).toMap
  combined.foreach((k, v) => println(f"Month: $k, sales figure: $v"))