import org.junit.Test
import junit.framework.TestCase
import org.junit.Assert._
import ModuleMarks._

class MyTests {
  @Test def testGradeFail(): Unit = {
    assertEquals("20 fro {0..39}", Fail, getClassification(20))
  }

  @Test def testGradeThird(): Unit = {
    assertEquals("45 from {40..49", Third, getClassification(45))
  }

  @Test def testGradeLowerSecond(): Unit = {
    assertEquals("55 from {50..59", LowerSecond, getClassification(55))
  }

  @Test def testGradeUpperSecond(): Unit = {
    assertEquals("65 from {60..69", UpperSecond, getClassification(65))
  }

  @Test def testGradeFirst(): Unit = {
    assertEquals("75 from {70..79", First, getClassification(75))
  }

  @Test def testFailToThirdBoundary(): Unit = {
    assertEquals("40 from {40..49}", Third, getClassification(40))
  }

  @Test def testThirdToLowerSecondBoundary(): Unit = {
    assertEquals("50 from {50..59", LowerSecond, getClassification(50))
  }

  @Test def testLowerSecondToUpperSecondBoundary(): Unit = {
    assertEquals("60 from {60..69}", UpperSecond, getClassification(60))
  }

  @Test def testUpperSecondToFirstBoundary(): Unit = {
    assertEquals("70 from {70..79}", First, getClassification(70))
  }

  @Test def testUpperBoundary(): Unit = {
    assertEquals("100 from {71..100}", First, getClassification(100))
  }

  @Test (expected = classOf[IllegalArgumentException]) def testIntUpperBoundary(): Unit = {
    getClassification((Int.MaxValue))
  }

  @Test (expected = classOf[IllegalArgumentException]) def testIntLowerBoundary(): Unit = {
    getClassification((Int.MinValue))
  }

  @Test (expected = classOf[IllegalArgumentException]) def testIllegalNegative(): Unit = {
    getClassification(-5)
  }

  @Test (expected = classOf[IllegalArgumentException]) def testGreaterThanMaxValue(): Unit = {
    getClassification(105)
  }
}