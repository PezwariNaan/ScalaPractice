object arrays1 {
  def main(args: Array[String]): Unit = {
    var names: Array[String] = new Array[String](10)
    names(0) = "William"
    names(1) = "Frederick"
    names(8 / 4) = "Algenon"
    println(names(2))
    println(names(0))
    println(names(5))
  }
}