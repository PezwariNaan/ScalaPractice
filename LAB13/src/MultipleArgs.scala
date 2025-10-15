
def largerOf(c: Int, d: Int): Int = if (c > d) c else d

def smallerOf3(a: Int, b: Int, c: Int): Int = {
  List(a, b, c).min
}

def medianOf3(a:Int, b:Int, c:Int): Int = {
  List(a, b, c).sorted.apply(1)
}

def gcd(a: Int, b: Int): Int = {
  var x = a
  var y = b

  while (x != y) {
    while (x < y) {
      y = y - x
    }
    while (y < x) {
        x = x - y
    }
  }
  x
}

@main
def MultipleArgs(): Unit = {
  for (a <- 1 to 3; b <- 1 to 3) {
    println(s"Larger of $a and $b is ${largerOf(a,b)}")
  }

  println(smallerOf3(9, 7, 3))
  println(medianOf3(9, 54, 4))
  println(gcd(36, 12))
}

