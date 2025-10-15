@main
def simpleStrings(): Unit =
  var s1: String = "Dealing with strings"
  var s2: String = "Playing"
  var s3: String = s2 + s1.substring(7)

  println(s3)
  println(s3.toUpperCase)
  println(s3.substring(0, 7))
  println(s3.startsWith(s2))
  println(s3.endsWith(s1))
  println(s3.substring(0, s3.indexOf('s')) + s3.substring(s3.indexOf('s'),
    s3.indexOf('s') + 1).toUpperCase + s3.substring(s3.indexOf('s') + 1))