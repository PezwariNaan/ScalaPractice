@main
def buggy(): Unit =
  var my_char: Char = 'a'
  var five: Float = 5.1

  println(f"The data is $my_char%c and $five%.1f")