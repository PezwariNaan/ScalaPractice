import java.security.KeyStore.TrustedCertificateEntry

@main
def loops3(): Unit = {
  var widgets_made: Int = 0
  val widgets_required: Int = 25
  var flag: Boolean = true

  while (flag) {
    println("Widgets made so far: " + widgets_made)
    widgets_made += 1
    if (widgets_made > widgets_required)
      flag = false
  }
}