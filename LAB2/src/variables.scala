@main
def vars(): Unit =
  var option1: String = "good"
  var option2: String = "bad"
  var option3: String = "educational"

  println("Hello " + option1 + " world!")
  println("Today the weather is " + option2)
  println("So far the module is  " + option3)

  println(f"\n\nSometimes the world is a $option1%s place,\nand sometimes it is a $option2%s place.")
