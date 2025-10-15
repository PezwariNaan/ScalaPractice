import scala.io.StdIn._

@main
def challenge1(): Unit =
  val months: Array[String] = Array("Jan", "Feb", "Mar", "Apr", "May", "Jun", "July", "Aug", "Sep", "Oct", "Nov", "Dec")
  val searchTerm: String = readLine("Enter a char: ")
  searchTerm.length match {
    case 1 => months.filter (_.startsWith (searchTerm.toString) ).foreach (println (_) )
    case _ => println("Please enter a valid char.")
  }