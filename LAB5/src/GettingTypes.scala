import scala.io.StdIn._

@main
def gettingTypes(): Unit =
  print("Initial: ")
  val initial: Char = readChar()

  print("House Number: ")
  val houseNumber: Int = readInt()

  val address: String = readLine("Address: ")
  val phoneNumber: String = readLine("Phone Number: ")

  print("Salary: ")
  val salary: Int = readInt()

  val msg: String = f"Hello $initial,\nYou live at $houseNumber $address.\nYour phone number is $phoneNumber and you make £$salary"
  print(msg)