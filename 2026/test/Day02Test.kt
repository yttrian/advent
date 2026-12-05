import kotlin.test.Test
import kotlin.test.assertEquals

class Day02Test {
    val day = Day02(readInput("Day02.txt"))

    @Test
    fun part1() {
        assertEquals(expected = 11, actual = Day02(listOf("roygbv")).part1())
        assertEquals(expected = 30, actual = Day02(listOf("vbgyor")).part1())
        assertEquals(expected = 35, actual = Day02(listOf("vvvvvv")).part1())
        println(day.part1())
    }

    @Test
    fun part2() {
        assertEquals(expected = 33, actual = Day02(listOf("vrvbvg")).part2())
        assertEquals(expected = 55, actual = Day02(listOf("groovyyoyo")).part2())
        assertEquals(expected = 103, actual = Day02(listOf("roygbvroygbvroygbv")).part2())
        println(day.part2())
    }

    @Test
    fun distance() {
        assertEquals(expected = 6, actual = Day02.distance('r', 'r'))
    }
}
