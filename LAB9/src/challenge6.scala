import scala.io.StdIn._

@main
def challenge6(): Unit = {
  var arr: Array[Int] = new Array[Int](20)
  for (i <- arr.indices) {
    print(f"${i + 1}) Enter a number: ")
    arr(i) = readInt()
  }

  print(arr.slice(2, 19).reverse.filter(_ % 2 == 0).mkString(" "))
}
