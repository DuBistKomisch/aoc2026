fun main() = Day03.solve()

object Day03 : Day {
    override fun part1(input: String): Int {
        val grid = parse(input)
        val maxSize = maxSquareSize(grid)
        return grid.sumOf { point ->
            (1..maxSize).count { size -> hasSquare(grid, point, size) }
        }
    }

    override fun part2(input: String): Int {
        val grid = parse(input)
        val maxSize = maxSquareSize(grid)
        return grid.sumOf { point ->
            (1..maxSize).sumOf { size ->
                (0..minOf(size - 1, point.x)).count { rotation -> hasSquare(grid, point, size, rotation) }
            }
        }
    }
}

private fun hasSquare(grid: Set<Point>, point: Point, size: Int, rotation: Int = 0): Boolean {
    val side = Point(size - rotation, rotation)
    val perp = side.rotate90()
    return point + side in grid && point + perp in grid && point + side + perp in grid
}

private fun parse(input: String): Set<Point> = buildSet {
    input.lineSequence().forEachIndexed { y, line ->
        line.forEachIndexed { x, c ->
            if (c == '#') {
                add(Point(x, y))
            }
        }
    }
}

private fun maxSquareSize(grid: Set<Point>): Int =
    minOf(grid.maxOf { it.x }, grid.maxOf { it.y })