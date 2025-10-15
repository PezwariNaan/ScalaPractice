object filters8 {
  def main(args: Array[String]): Unit = {
    val weekDays = "Monday" :: "Tuesday" :: "Wednesday" ::
      "Thursday" :: "Friday" :: "Saturday" :: "Sunday" :: Nil;
    val sortedDays = weekDays.sorted
    val sortedReverseDays = weekDays.sortWith(_ > _)
    println(weekDays);
    println(sortedDays)
    println(sortedReverseDays)
  }
}