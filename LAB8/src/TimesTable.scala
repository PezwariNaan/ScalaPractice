import scala.io.StdIn._

@main
def timesTable(): Unit =
  print("Pick a number: ")
  val num: Int = readInt()
  List.tabulate(13)(n => println(f"$num times $n is ${num * n}"))