import scala.io.StdIn._

def shiftChar(c: Char, by: Int): Char = {
  var asciiValue = c.toInt
  val difference = (asciiValue - 'a' + by) % 26
  asciiValue = 'a' + difference
  return asciiValue.toChar
}

@main
def caesar(): Unit =
  print("Enter Plaintext: ")
  val plaintext: String = readLine()
  print("Shift amount: ")
  val shiftBy = readInt()
  var cipherText: String = ""

  for (c <- plaintext) {
    cipherText = cipherText + shiftChar(c, shiftBy)
  }

  print(cipherText)
