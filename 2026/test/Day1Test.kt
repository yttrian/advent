import org.junit.jupiter.api.Test

class Day1Test {
    private val day = Day1("Day01.txt".readInput())

    @Test
    fun part1() {
        println(day.part1())
    }

    @Test
    fun part2() {
        println(day.part2())
    }
}
