class Day01(override val input: List<String>) : Solution {
    val ranked = input
        .groupingBy { it }.eachCount()
        .entries.sortedBy { it.value }
        .map { it.key.toInt() }

    fun List<Int>.product() = reduce { acc, i -> acc * i }

    override fun part1(): Int = ranked.takeLast(n = 3).product()

    override fun part2(): Int = ranked.take(n = 3).product()
}
