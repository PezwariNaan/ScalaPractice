import scala.io.StdIn._

@main
def inxoutx(): Unit = {
  print("Enter a number: ")
  val x = readInt()

  println(f"You entered $x")
  println(f"$x squared is ${x * x}")
}
