class Counter{
  private var value: Int = 0
  def inc(): Unit = {
    value += 1
  }

  def inc(v: Int): Unit = {
    value += v
  }

  def getValue: Int = {
    value
  }

  def setValue(v: Int): Unit = {
    value = v
  }

  def reset(): Unit = {
    value = 0
  }
}
object UseCounter {
  def main(args: Array[String]): Unit = {
    var counter1: Counter = new Counter()
    println("counter 1: "+counter1.getValue)
    counter1.inc()
    println("counter 1: "+counter1.getValue)
    counter1.inc(5)
    println(s"counter 1: ${counter1.getValue}")
    counter1.setValue(99999)
    println(s"counter 1: ${counter1.getValue}")
    counter1.reset()
    println(s"counter 1: ${counter1.getValue}")
  }
}