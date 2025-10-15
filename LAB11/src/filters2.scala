object filters2 {
  def main(args: Array[String]): Unit = {
    val longDay = 7
    val weekDays = "Monday" :: "Tuesday" :: "Wednesday" ::
      "Thursday" :: "Friday" :: "Saturday" :: "Sunday" :: Nil;
    val longDays = weekDays.filter(_.length > longDay)
    val tDays = weekDays.filter(_.startsWith("T"))
    println(weekDays);
    println(longDays);
    println(tDays);
  }
}