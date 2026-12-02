fun String.readInput() =
    Thread.currentThread().contextClassLoader.getResourceAsStream(this)!!.bufferedReader().use { it.readLines() }
