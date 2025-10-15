object Counter {
  private var counter: Int = 0
  
  def getValue: Int = counter
  def setValue(newValue: Int): Unit = counter = newValue
  def reset(): Unit = counter = 0
  def inc(): Unit = counter += 1
  def inc(n: Int): Unit = {
    for (i <- 1 to n) inc()
  }
}
