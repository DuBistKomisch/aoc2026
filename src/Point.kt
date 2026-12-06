/** A 2D grid coordinate, or an offset between two of them. `y` grows downwards, matching line order in the input. */
data class Point(val x: Int, val y: Int) {
    operator fun plus(other: Point): Point = Point(x + other.x, y + other.y)
    operator fun minus(other: Point): Point = Point(x - other.x, y - other.y)

    /** Turns this offset a quarter-turn, which appears clockwise on screen because `y` grows downwards. */
    fun rotate90(): Point = Point(-y, x)
}
