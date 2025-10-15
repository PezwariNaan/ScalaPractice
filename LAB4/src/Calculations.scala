@main
def Speed(initial: Int, acceleration: Int, time: Int): Unit =
  print(f"Initial: $initial\nAcceleration: $acceleration\nTime: $time\n")
  print(f"Total: ${initial + acceleration * time }")