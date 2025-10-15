import scala.math._

val even: Int => Boolean = x => x % 2 ==0
val odd: Int => Boolean = x => x % 2 != 0
val inv: Boolean => Boolean = x => !x
val negative: Int => Boolean = x => x < 0
val pal: String => Boolean = x => x == x.reverse
val strlen: String => Int = x => x.length
val bracket: String => String = x => f"[$x]"

def prime(n: Long): Boolean = {
  if (n < 2) return false
  var i: Long = 2
  while (i <= sqrt(n).ceil.toLong) {
    if (n % i == 0 && i !=n) return false
    i += 1
  }
  true
}

def perfect(n: Long): Boolean = {
  if (n <= 1) return false
  var divisors: List[Long] = List()
  for (k <- 1L to sqrt(n).ceil.toLong) {
    if (n % k == 0) {
      divisors = k :: divisors
      val paired = n / k
      if (paired != k && paired != n) divisors = paired:: divisors
    }
  }
  divisors.sum == n
}

def digitToWord(n: String): Int = {
  n match {
    case "Zero" => 0
    case "One" => 1
    case "Two" => 2
    case "Three" => 3
    case "Four" => 4
    case "Five" => 5
    case "Six" => 6
    case "Seven" => 7
    case "Eight"=> 8
    case "Nine" => 9
    case _ => -1
  }
}

def leapYear(year: Int): Boolean = {
  var isLeapYear = false
  if (year % 400 == 0)
    isLeapYear = true
  else if (year % 100 == 0)
    isLeapYear = false
  else if (year % 4 == 0)
    isLeapYear = true
  else {
    isLeapYear = false
  }

  isLeapYear
}

val perfect: Long => Boolean = n =>  (1L to sqrt(n).ceil.toLong).filter(x => n % x == 0).sum == n

def countDivisors(n: Int): Int = {
  var d: Int = 0
  for (k <- 1 until n) {
    if (n % k == 0) {
      d = d + 1
    }
  }
  d
}

def countDivisorsV2(n: Int): Int = ( 1 until n ).count(k => n % k == 0)

val countDivisorsV3: Int => Int = n => (1 until n).count(k => n % k == 0)

@main
def MyFuns(): Unit = {
  println(even(5))
  println(even(6))
  println(inv(true))
  println(negative(-5))
  println(pal("bab"))
  println(strlen("12345"))
  println(bracket("123"))
  println((1 to 10) map (x => x + 1))
  println((1 to 10) map (x => x + 10 + 3))
  println((1 to 10) map (x => x + 10 + 3) filter (n => n % 3 == 0))
  println(countDivisors(10))
  println(countDivisorsV2(10))
  println(countDivisorsV3(10))
  println(prime(9908709709L))
  println((1L to 10L) map prime)
  println((1 to 100000) filter perfect)
  println(digitToWord("Five"))
  println(leapYear(2012))
}
