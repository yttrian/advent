class Day02(override val input: List<String>) : Solution {
    val program = input.first()

    override fun part1(): Int = "r$program".zipWithNext().sumOf { (a, b) -> distance(a, b) }

    override fun part2(): Int {
        fun drive(from: Char, options: List<Char>): Int =
            options.distinct().maxByOrNull { option ->
                distance(from, option)
            }?.let { best ->
                distance(from, best) + drive(best, options - best)
            } ?: 0

        return drive('r', program.toList())
    }

    companion object {
        fun road(): Sequence<Char> = generateSequence { "roygbv".toList() }.flatten()

        fun distance(from: Char, to: Char): Int =
            road().dropWhile { it != from }.drop(1).takeWhile { it != to }.count() + 1
    }
}
