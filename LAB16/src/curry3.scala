
def bracket(left: String)(right: String)(whatever:String): String =
  left + whatever + right

@main
def curry3(): Unit = {
  val my_list: List[String] = List("apple","pear","banana","peach")

  println(my_list.map( bracket("[")("]") ))
}