object UseBirthdays {
  def main(args: Array[String]): Unit = {
    var b1: Birthdays = new Birthdays("Perry", 3, 12, 1995)
    var b2: Birthdays = new Birthdays("Ben", 27, "Jan", 1957)
    var b3: Birthdays = new Birthdays("Jerry", 4, "Feb", 1962)
    var b4: Birthdays = new Birthdays("Tom", 10, "11", 2001)
    var b5: Birthdays = new Birthdays("Harry", 4, "Nov", 2010)
    var b6: Birthdays = new Birthdays("Allen", 28, "9", 1987)
    var b7: Birthdays = new Birthdays("Barry", 7, "Mar", 2002)

    val allBirthdays: List[Birthdays] = List(b1, b2, b3, b4, b4, b5, b7)

    allBirthdays.filter(x => x.getBirthday == "10/11/2001").foreach(x => println(x.getBirthday))

    allBirthdays.filter(x => x.getName == "Perry").foreach(x => println(x.getName))
  }
}
