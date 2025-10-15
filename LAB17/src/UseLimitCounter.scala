object UseLimitCounter {
  def main(args: Array[String]): Unit = {
    println(LimitCounter.getLowerLimit)
    LimitCounter.inc()
    println(LimitCounter.getValue)
    LimitCounter.setValue(10)
    println(LimitCounter.getValue)
  }
}
