import scala.annotation.tailrec

@tailrec
def countdown(n: Int): Unit = {
  print(f"$n ")
  if (n<=0)
    println("Stopped")
  else
    countdown(n - 1)
}

@tailrec
def countTo10(n: Int): Unit = {
  print(f"$n ")
  if (n >= 10)
    println("Stopped")
  else
    countTo10(n + 1)
}

@tailrec
def countToN(n: Int, end: Int): Unit = {
  print(f"$n ")
  if (n >= end)
    println("Stopped")
  else
    countToN(n + 1, end)
}

@tailrec
def reverseCountToN(end: Int, n: Int): Unit = {
  print(f"$n ")
  if (n <= end)
    println("Stopped")
  else
    reverseCountToN(end, n - 1)
}

def factorial(n: Int): Int = {
  if (n <= 2)  2
  else
     n * factorial(n - 1)
}

def sumFromTo(from: Int, to: Int): Int = {
//  if (from == to) from
//  else if (from > to) 0
//  else sumFromTo(from + 1, to) + from
  var n: Int = from
  var total: Int = 0

  while(n <= to) {
    total += n
    n = n + 1
  }

  total
}

def sumList(xs: List[Int]): Int = {
  if (xs.isEmpty) 0
  else xs.head + sumList(xs.tail)
}

def prodList(xs: List[Int]): Int = {
  if (xs.isEmpty) 1
  else xs.head * prodList(xs.tail)
}

def allTrue(bs: List[Boolean]): Boolean = {
  if (bs.isEmpty) true
  else allTrue(bs.tail) && bs.head
}

@tailrec
def anyTrue(bs: List[Boolean]): Boolean = {
  if (bs.isEmpty) return false
  else if(bs.head) return true
  anyTrue(bs.tail)
}

def fibonacci(n: BigInt): BigInt =
  if (n==0) 0
  else if (n==1) 1
  else fib(0, 1, n-2)

@tailrec
def fib(a: BigInt, b: BigInt, n: BigInt): BigInt =
  if (n==0) a+b
  else fib(b, a+b, n-1)

def fibo(n: BigInt): BigInt = {
  if (n <= 1) n
  else fibo(n - 1) + fibo(n - 2)
}

@main
def Recursion1(): Unit = {
  countdown(50)
  countTo10(2)
  countToN(20, 90)
  reverseCountToN(20, 90)
  println(factorial(5))
  println(sumFromTo(7, 7))
  println(sumList(List()))
  println(sumList(List(1)))
  println(sumList(List(2, 4, 7, 9)))
  println(sumList((1 to 20).toList))
  println(allTrue(List(true, true)))
  println(anyTrue(List(false, false)))
  println(fibo(5))

  var t0 = System.nanoTime()
  var fib32 = fibonacci(32)
  var t1 = System.nanoTime()

  println(s"Fib(32) = $fib32. Took ${t1 - t0}ns")
  t0 = System.nanoTime()
  fib32 = fibo(32)
  t1 = System.nanoTime()
  println(s"Fib(32) = $fib32. Took ${t1 - t0}ns")
}
