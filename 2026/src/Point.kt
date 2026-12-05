/**
 * A point in 2D space. Always useful in AOC.
 */
data class Point(val x: Int, val y: Int)

operator fun Point.plus(other: Point) = Point(x = this.x + other.x, y = this.y + other.y)
operator fun Point.minus(other: Point) = Point(x = this.x - other.x, y = this.y - other.y)

fun Point.flip() = Point(x = this.y, y = this.x)
fun Point.invY() = copy(y = -this.y)
