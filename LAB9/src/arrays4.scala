import Array._
import scala.util.Random._
object arrays4 {
  def main(args: Array[String]): Unit = {
    var columns = 4;
    var rows = 6;
    var matrix = ofDim[Int](columns, rows)
    // build a matrix
    for (outer <- 0 until columns) {
      for (inner <- 0 until rows - 1) {
        matrix(outer)(inner) = nextInt(40);
      }
    }

//    matrix(matrix.length - 1)(matrix(0).length - 1) = matrix(matrix.length - 1).sum
    for (arr <- matrix) {
      arr(arr.length - 1) = arr.sum
    }
    // Print two dimensional array
    for (outer2 <- 0 until columns) {
      for (inner2 <- 0 until rows) {
        print(f"${matrix(outer2)(inner2)}%5d |");
      }
      println();
    }
  }
}