@main
def stringsAndLists(): Unit =
  var s1: List[String] = List("Mary", "had", "a", "little", "lamb")

  s1.map(n => n.head.toUpper).foreach(c => print(f"$c "))

  println()

  s1.foreach(c => print(f"${c.head.toUpper} "))

  println()

  for (s <- s1) {
    print(f"${s.head.toUpper} ")
  }

  println()

  s1.foreach(s => print(f"${s(0).toUpper} "))

  println()

  var i: Int = 0
  while (i < s1.length) {
    print(f"${s1(i)(0).toUpper} ")
    i += 1
  }