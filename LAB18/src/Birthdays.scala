import MonthValue.MonthString

enum MonthValue {
  case MonthInt(value: Int)
  case MonthString(value: String)
}

class Birthdays(private var name: String,
                private var day: Int,
                private var month: MonthValue,
                private var year: Int) {

  def this(name: String, day: Int, month: Int, year: Int) = {
    this(name, day, MonthValue.MonthInt(month), year)
  }

  def this(name: String, day: Int, month: String, year: Int) = {
    this(name, day, MonthValue.MonthString(month), year)
  }

  def getBirthday: String = {
    month match {
      case i: MonthValue.MonthInt    => f"$day/${i.value}/$year"
      case s: MonthValue.MonthString => f"$day/${s.value}/$year"
    }
  }

  def getName: String = {
    name
  }
}
