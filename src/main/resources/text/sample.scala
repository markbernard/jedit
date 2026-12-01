@main def hello(name: String = "World"): Unit =
  // 'val' creates an immutable constant (preferred)
  val greeting = "Hello"
  
  // 'var' creates a mutable variable
  var count = 1
  count += 1

  // String interpolation using the 's' prefix
  println(s"$greeting, $name! (Run #$count)")
