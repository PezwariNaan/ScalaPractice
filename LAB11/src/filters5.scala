import java.io._

object filters5 {
  def main(args: Array[String]): Unit = {
    val filePath = "H:\\Scala\\CSTP\\LAB10\\src"
    val fileExt = ".scala"
    val filesHere = (new File(filePath)).listFiles
    for {
      file <- filesHere
      if file.isFile
      fileName = file.getName
      if fileName.endsWith(fileExt)
    } yield {
      println(fileName)
    }
  }
}