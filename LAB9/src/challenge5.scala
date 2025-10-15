import scala.io.StdIn._

@main
def challenge5(): Unit = {
  var arr: Array[Int] = new Array[Int](10)
  for (i <- arr.indices) {
    print(f"${i + 1}) Enter a number: ")
    arr(i) = readInt()
  }

  print(arr.reverse.mkString(" "))
}
