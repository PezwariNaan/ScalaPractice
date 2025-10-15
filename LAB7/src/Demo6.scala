import scala.io.StdIn._

def cToF(temp: Double): Double = (temp * 1.8) + 32
def fToC(temp: Double): Double =  ((temp - 32) * 5) / 9
def fToK(temp: Double): Double =  cToK(fToC(temp))
def cToK(temp: Double): Double = temp + 273.15
def kToC(temp: Double): Double = temp - 273.15
def kToF(temp: Double): Double = kToC(cToF(temp))

def convert(temp: Double, options:Array[String], currentUnit: String): Unit = {
  println("Convert Temperature?")
  options.foreach(c => print(f" $c "))
  val conversion: String = readLine().toUpperCase
  (currentUnit, conversion) match {
    case ("C", "F") => println(f"${cToF(temp)}%.2fF")
    case ("C", "K") => println(f"${cToK(temp)}%.2fK")
    case ("F", "C") => println(f"${fToC(temp)}%.2fC")
    case ("F", "K") => println(f"${fToK(temp)}%.2fK")
    case ("K", "C") => println(f"${kToC(temp)}%.2fC")
    case ("K", "F") => println(f"${kToF(temp)}%.2fF")
    case (_, _) => println("Invalid option")
  }
}

@main
def demo6(): Unit = {
  var running: Boolean = true
  while (running) {
    val options: Array[String] = Array("K", "C", "F")
    val temp = readLine("Enter a temperature: ")

    print("Select a unit or Q to quit (")
    options.foreach(c => print(f" $c "))
    print(")\n>>")
    val temp_unit: String = readLine().toUpperCase()

    temp_unit match {
      case "K" | "C" | "F" =>
        println(temp + temp_unit)
        options(options.indexOf(temp_unit)) = ""
        convert(temp.toDouble, options, temp_unit)
      case "Q" => running = false
      case _ => println("Please choose a valid unit")
    }
  }
}
