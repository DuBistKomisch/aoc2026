import java.io.File

fun main() {
    val input = File("input/d03").readText()

    println(part1("""
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
        """.trimIndent()))
    println(part1("""
        #####
        #####
        #####
        #####
        #####
        """.trimIndent()))
    println(part1(input))
    println(part2("""
        .#...
        ....#
        .....
        #....
        ...#.
        """.trimIndent()))
    println(part2("""
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
        """.trimIndent()))
    println(part2("""
        #######
        #######
        #######
        #######
        #######
        #######
        #######
        """.trimIndent()))
    println(part2(input))
}

private fun part1(input: String): Int {
    val grid = parse(input)
    val maxSize = maxSquareSize(grid)
    return grid.sumOf { point ->
        (1..maxSize).count { size -> hasSquare(grid, point, size) }
    }
}

private fun part2(input: String): Int {
    val grid = parse(input)
    val maxSize = maxSquareSize(grid)
    return grid.sumOf { point ->
        (1..maxSize).sumOf { size ->
            (0..<size).count { rotation -> hasSquare(grid, point, size, rotation) }
        }
    }
}

private fun hasSquare(grid: Set<Point>, point: Point, size: Int, rotation: Int = 0): Boolean {
    val side = Point(size - rotation, rotation)
    val perp = side.rotate90()
    return point + side in grid && point + perp in grid && point + side + perp in grid
}

private data class Point(val x: Int, val y: Int) {
    operator fun plus(other: Point) = Point(x + other.x, y + other.y)
    fun rotate90(): Point = Point(-y, x)
}

private fun parse(input: String): Set<Point> = buildSet {
    input.trim().lineSequence().forEachIndexed { y, line ->
        line.forEachIndexed { x, c ->
            if (c == '#') {
                add(Point(x, y))
            }
        }
    }
}

private fun maxSquareSize(grid: Set<Point>): Int =
    minOf(grid.maxOf { it.x }, grid.maxOf { it.y })