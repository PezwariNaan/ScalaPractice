
def eq(c: Char)(d:Char): Boolean = c == d

def checkLen(len: Int)(word: String): Boolean = word.length == len

@main
def curry2(): Unit = {
  val myList: List[String] = List("apple","pear","banana","peach")

  println("aardvark".toList.filter(eq('a')))
  println(myList.filter(checkLen(5)))
}