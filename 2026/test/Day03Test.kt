import kotlin.test.Test
import kotlin.test.assertEquals

class Day03Test {
    val day = Day03(readInput("Day03.txt"))

    @Test
    fun part1() {
        assertEquals(expected = 5, actual = Day03(listOf("#.#.#", ".....", "#.#.#", ".....", "#.#.#")).part1())
        assertEquals(expected = 30, actual = Day03(listOf("#####", "#####", "#####", "#####", "#####")).part1())
        println(day.part1())
    }

    @Test
    fun part2() {
        assertEquals(expected = 1, actual = Day03(listOf("#...#", ".....", ".....", ".....", "#...#")).part2())
        assertEquals(expected = 1, actual = Day03(listOf(".#...", "....#", ".....", "#....", "...#.")).part2())
        assertEquals(expected = 1, actual = Day03(listOf("..#..", ".....", "#...#", ".....", "..#..")).part2())
        assertEquals(expected = 5, actual = Day03(listOf("#.###", ".##.#", "##.##", ".#.#.", ".##.#")).part2())
        assertEquals(expected = 196, actual = Day03(List(size = 7) { "#######" }).part2())
        println(day.part2())
    }
}
