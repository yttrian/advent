fun readInput(name: String) =
    Thread.currentThread().contextClassLoader.getResourceAsStream(name)!!.bufferedReader().use { it.readLines() }
