import scala.io.StdIn._
import Array._

object eratosthenes_sieve {
  def main(args: Array[String]): Unit = {
    print("Enter a number greater than 1: ");
    var maxPrime: Int = readInt();
    if (maxPrime > 1) {
      val primes = Array.fill(maxPrime)(true);
      var maxNum = math.sqrt(maxPrime).toInt;
      var inner = 0;
      var index = 0;
      for (lcv <- 2 to maxNum) {
        if (primes(lcv)) {
          while (inner < maxPrime) {
            index = (lcv * 2) + (inner * lcv)
            if (index < maxPrime) {
              primes(index) = false
            }
            inner += 1
          }
          inner = 0
          index = 0
        }
      }
      println("The list of prime numbers up to the entered number is: ")
      for (
        lcv <- 0 until maxPrime
        if primes(lcv)
      ) {
        print(lcv + ", ");
      }
    }
    else
      println("Entered value must be greater than 1")
  }
}