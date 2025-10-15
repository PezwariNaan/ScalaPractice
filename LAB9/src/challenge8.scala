@main
def challenge8(): Unit =
  val months: Array[String] = Array("Jan", "Feb", "Mar", "Apr", "May", "Jun","Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
  val sales: Array[Int] = Array (100, 90, 120, 150, 160, 170, 170, 120, 140, 100, 100, 90)

  months.zip(sales).foreach(i => println(f"${i(0)} : ${i(1)}"))

  println()
  // Print Quarter Sum
//  val quarters: Array[Int] = new Array[Int](4)
//  quarters(0) = sales.slice(0, 3).sum
//  quarters(1) = sales.slice(3, 6).sum
//  quarters(2) = sales.slice(6, 9).sum
//  quarters(3) = sales.slice(9, 12).sum

  val quarters: Array[Int] = sales.grouped(3).map(_.sum).toArray
  val named_quarters: Array[String] = months.grouped(3).map(mon => f"${mon(0)} - ${mon(2)}").toArray

  quarters.foreach(n => println(f"Quarter: ${quarters.indexOf(n) + 1} : $n"))

  println()

  named_quarters.zip(quarters).foreach((a, b) => print(f"$a : $b\n"))


// Print Quarter Names & Sum
//  months.zip(sales).foreach(i => println(f"${i(0)} : ${i(1)}"))
