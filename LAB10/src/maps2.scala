object maps2 {
  def main(args: Array[String]): Unit = {
    // define a mutable map who's keys and values are string
    var santa = scala.collection.mutable.Map[String,
      String]();
    santa("name") = "Santa";
    santa += "age" -> "21";
    santa("dob") = "25/12/400";
    santa.put("lang", "elvish");
    println("Check if santa Map is empty:object maps2 { " +
      santa.isEmpty + " }")
    println("Keys in santa Map : " + santa.keys)
    println("Values in santa Map: " + santa.values)

    for ((key, value) <- santa)
      println(f"Key: $key, value: $value")

    santa.foreach(key => println(key._1 + " = " + key._1))

  }
}