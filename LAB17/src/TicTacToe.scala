import scala.compiletime.uninitialized

object TicTacToe {
  import Array._

  private class Player

  private case object O extends Player
  private case object X extends Player

  private var player: Player = uninitialized
  private var turn: Int = 1

  private val winConditions: List[((Int, Int), (Int, Int), (Int, Int))] = List(
    ((1, 0), (1, 1), (1, 2)), // middle row
    ((2, 0), (2, 1), (2, 2)), // bottom row
    ((0, 0), (1, 0), (2, 0)), // left column
    ((0, 1), (1, 1), (2, 1)), // middle column
    ((0, 2), (1, 2), (2, 2)), // right column
    ((0, 0), (1, 1), (2, 2)), // main diagonal
    ((0, 2), (1, 1), (2, 0))  // anti-diagonal
  )

  private def optPlayerToChar(p: Option[Player]): Char = p match {
    case None => ' '
    case Some(O) => 'O'
    case Some(X) => 'X'
    case Some(_) => ' '
  }
  private var grid: Array[Array[Option[Player]]] = ofDim[Option[Player]](3, 3)

  def reset(): Unit = {
    player = X
    turn = 1
    for (i <- 0 to 2; j <- 0 to 2)
      grid(i)(j) = None
  }

  private def showGrid(): Unit = {
    println()
    for (j <- 0 to 2) {
      print(" " + optPlayerToChar(grid(0)(j)))
      print(" | " + optPlayerToChar(grid(1)(j)))
      print(" | " + optPlayerToChar(grid(2)(j)))
      println()
      if (j < 2) println(" --- --- --- ")
    }
    println()
  }

  private def winner(p: Player): Boolean = {
    winConditions.exists {
      case ((r1, c1), (r2, c2), (r3, c3)) =>
        grid(r1)(c1).contains(p) &&
        grid(r2)(c2).contains(p) &&
        grid(r3)(c3).contains(p)
    }
  }

  private def inputMove(): Unit = {
    println("X: ")
    val x = scala.io.StdIn.readInt()

    println("Y: ")
    val y = scala.io.StdIn.readInt()

    grid(y)(x) = Some(player)

    player match {
      case X => player = O
      case O => player = X
    }
  }

  def main(args: Array[String]): Unit = {
    reset()
    while (turn < 9 && !winner(X) && !winner(O)) {
      println(s"It is ${optPlayerToChar(Some(player))}'s turn")
      showGrid()
      inputMove()
    }

    showGrid()

    if (winner(X))
      println(s"${optPlayerToChar(Some(X))} won")
    else if (winner(O))
      println(s"${optPlayerToChar(Some(O))} won")
    else
      println("It's a draw")
  }
}