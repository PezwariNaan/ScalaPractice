import scala.io.StdIn._

@main
def gettingString(): Unit =
  print("What is your first name: ")
  val first:String = readLine()

  val last: String = readLine("And your last name: ")

  val title: String = readLine("Do you Have a title: ")

  println(f"Your name is $title $first $last")
