import Array._
object arrays3 {
  def main(args: Array[String]): Unit = {
    var columns = 4;
    var rows = 3;
    var matrix = ofDim[Int](columns, rows)
    // assign values manually to the array
    matrix(0)(0) = 5;
    matrix(3)(2) = 8;
    // Print two dimensional array
    for (outer2 <- 0 until columns) {
      for (inner2 <- 0 until rows) {
        print(" " + matrix(outer2)(inner2));
      }
      println();
    }
  }
}