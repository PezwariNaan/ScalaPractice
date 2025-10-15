@main
def sumton(): Unit =
  val N: Int = 10
  val sum = N * (N + 1) / 2

  print(f"The sum from 1 to $N is $sum")