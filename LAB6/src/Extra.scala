@main
def extra(): Unit =

  val xs: List[Int] = List.range(0, 25)
  println(xs)

  // init
  println(xs.init) // Returns a list with all elements bar the last

  // last
  println(xs.last) // Returns last element in the array

  // min
  println(xs.min) // Prints the smallest value in a list

  // max
  println(xs.max) // Prints the highest value in a list

  // sum
  println(xs.sum) // Sum all values in an array

  // product
  println(xs.product) // Get product of all values in an array

  // reverse
  println(xs.reverse) // Reverse a list

  // slice
  println(xs.slice(15, 23)) // Returns a 'slice' of an array from index to index or index to end

  // splitAt
  println(xs.splitAt(17)) // Returns a tuple of 2 strings consisting of 0 - > index and index -> end

  // take
  println(xs.take(6)) // Returns the number of elements specified from the start of the string

  // takeRight
  println(xs.takeRight(6)) // Same as take but from the end of the list

  // drop
  println(xs.drop(18)) // Returns a list with the element at the given element removed

  // dropRight
  println(xs.dropRight(18)) // Same as drop but from the end of the list