import scala.io.StdIn._

@main
def demo5(): Unit =
  var age = readLine("How old are you? ")

  val ageComment: String = age match {
    case "sixteen" => f"You may join the army at $age"
    case "eighteen" => f"You may vote at $age"
    case "twenty five" => f"You get cheaper insurance at $age"
    case "sixty seven" => f"You get to retire at $age"
    case _ =>  f"You are $age"
  }

  println(ageComment)
