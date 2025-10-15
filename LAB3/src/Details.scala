@main
def details(): Unit =
  val initial: Char = 'P'
  val day: Byte = 3
  val month: String = "Dec"
  val year: Short = 1995 //lol

  println(f"My first name initial is \"$initial\" and I was born on $day/$month/$year.")
