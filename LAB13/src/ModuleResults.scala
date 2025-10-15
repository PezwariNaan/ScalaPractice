
def getResult(courseWork: Int, exam: Int): String = {
  val weight: Double = 0.5
  val overallMark: Double = (courseWork * weight) + (exam * weight)

  if (overallMark >= 40)  "passed"
  else if (courseWork < 40 && exam >= 40)  "resit coursework"
  else if (courseWork >= 40 && exam < 40)  "resit exam"
  else if (courseWork < 40 && exam < 40)  "resit module"
  else  "Invalid inputs"
}

@main
def ModuleResults(): Unit = {
  println(getResult(40 , 40))
}