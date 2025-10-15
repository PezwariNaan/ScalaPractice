@main
def demo4(): Unit =
  var age = 25

  val ageComment: String = age match {
    case 16 => f"You may join the army at $age"
    case 18 => f"You may vote at $age"
    case 25 => f"You get cheaper insurance at $age"
    case 66 => f"You get to retire at $age"
    case _ =>  f"You are $age"
  }

  println(ageComment)