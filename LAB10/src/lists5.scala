object lists5 {
  def main(args: Array[String]): Unit = {
    val fruit1 = "apples" :: ("oranges" :: ("pears" :: Nil))
    val fruit2 = "mangoes" :: ("banana" :: Nil)

    val fruit1_dup = "kiwi" :: fruit1
    val fruit2_dup = "coconut" :: fruit2
    val fruit3 = fruit1_dup ::: fruit2_dup

    // use two or more lists with ::: operator
    var fruit = fruit1 ::: fruit2
    println("fruit1 ::: fruit2 : " + fruit)

    // use two lists with Set.:::() method
    fruit = fruit1.:::(fruit2)
    println("fruit1.:::(fruit2) : " + fruit)

    // pass two or more lists as arguments
    fruit = List.concat(fruit1, fruit2)
    println("List.concat(fruit1, fruit2) : " + fruit)

    println(fruit3)
  }
}