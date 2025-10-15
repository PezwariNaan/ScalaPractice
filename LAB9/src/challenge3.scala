@main
def challenge3(): Unit =
  print(Array.tabulate(10)(n => if (n % 2 == 0) 0 else 1).mkString(" "))