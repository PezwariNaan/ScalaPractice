import org.junit.Test
import org.junit.Assert._
import FindNextPrime._

class TestFindNextPrime {
  @Test def testNegativeIsPrime(): Unit = {
    assertFalse("Negative numbers are not prime", isPrime(-69))
  }

  @Test def testZeroIsPrime(): Unit = {
    assertFalse("Zero is not prime", isPrime(0))
  }

  @Test def testOneIsPrime(): Unit = {
    assertFalse("One is not prime", isPrime(1))
  }

  @Test def testTwoIsPrime(): Unit = {
    assertTrue("Two should be prime", isPrime(2))
  }

  @Test def testThreeIsPrime(): Unit = {
    assertTrue("Three should be prime", isPrime(3))
  }

  @Test def testFourIsPrime(): Unit = {
    assertFalse("Four should not be prime", isPrime(4))
  }

  @Test def testSevenIsPrime(): Unit = {
    assertTrue("Seven should be prime", isPrime(7))
  }
}