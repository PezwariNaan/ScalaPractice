object LimitCounter {
  // Vars
  private var lowerLimit: Int = 0
  private var upperLimit: Int = 10
  private var counter: Int = 0
  //////////////////////////////

  // Setters
  def reset(lower: Int, upper: Int): Unit = {
    lowerLimit = lower
    upperLimit = upper
    counter = 0
  }
  def setLowerLimit(lower: Int): Unit = {
    lowerLimit = lower
    if (counter < lower) counter = lower
  }
  def setUpperLimit(upper: Int): Unit = {
    upperLimit = upper
    if (counter > upper) counter = upper
  }
  def setValue(newValue: Int): Unit = counter =  if (newValue <= upperLimit && newValue >= lowerLimit) newValue else counter
  def setToLowerLimit(): Unit = counter = lowerLimit
  def setToUpperLimit(): Unit = counter = upperLimit
  def inc(): Unit = counter += 1
  def dec(): Unit = counter -= 1
  //////////////////////////////////

  // Getters
  def getLowerLimit: Int = lowerLimit
  def getUpperLimit: Int = upperLimit
  def getValue: Int = counter
  def isAtLowerLimit: Boolean = counter == lowerLimit
  def isAtUpperLimit: Boolean = counter == upperLimit
  ///////////////////////////////////
}
