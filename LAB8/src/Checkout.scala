import scala.io.StdIn._

@main
def checkout(): Unit =
  var total: Float = 0.0
  var running: Boolean = true
  var count: Int = 0

  while (running) {
    print("Price:   ")
    val price: Float = readFloat()

    if (price <= 0.0) {
      running = false
      print(f"Total:   $total  ($count items)")
    } else {
      total += price
      count += 1
    }
  }