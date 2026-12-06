fun main() = Day06(
    Point(47, 30),
    Point(29, 59),
    Point(56, 35),
    2026,
).solve()

data class Day06(
    val position1: Point,
    val position2: Point,
    val position3: Point,
    val target: Int,
) : Day {
    override fun part1(input: String): Int {
        val grid = arrangements(parse(input)).first()
        return grid[grid.size / 2][grid[0].size / 2]
    }

    override fun part2(input: String): String {
        for (grid in arrangements(parse(input))) {
            val offset = position1 - find(grid, 1)
            if (find(grid, 2) + offset != position2) continue
            if (find(grid, 3) + offset != position3) continue
            val solution = find(grid, target) + offset
            return "${solution.x},${solution.y}"
        }
        error("no suitable arrangement found")
    }
}

private fun parse(input: String): Map<Int, Set<Int>> = buildMap<Int, MutableSet<Int>> {
    input.lines().forEach { line ->
        val node = line.substringBefore('-').toInt()
        val neighbours = line.substringAfter('-').split(',').map { it.toInt() }
        getOrPut(node) { mutableSetOf() }.addAll(neighbours)
        neighbours.forEach { getOrPut(it) { mutableSetOf() }.add(node) }
    }
}

private fun arrangements(graph: Map<Int, Set<Int>>): Sequence<List<List<Int>>> = sequence {
    for (corner in graph.filterValues { it.size == 2 }.keys) {
        for (second in graph.getValue(corner)) yield(arrange(graph, corner, second))
    }
}

private fun arrange(graph: Map<Int, Set<Int>>, corner: Int, second: Int): List<List<Int>> {
    val border = graph.filterValues { it.size in 2..3 }.keys
    val size = border.size / 4 + 1
    val grid = MutableList(size) { MutableList(size) { 0 } }
    grid[0][0] = corner
    grid[0][1] = second
    val seen = mutableSetOf(corner, second)
    for (x in 2..<size) {
        grid[0][x] = graph.getValue(grid[0][x - 1]).first { it in border && seen.add(it) }
    }
    for (y in 1..<size) {
        for (x in 0..<size) {
            grid[y][x] = graph.getValue(grid[y - 1][x]).first { seen.add(it) }
        }
    }
    return grid
}

private fun find(grid: List<List<Int>>, target: Int): Point {
    for (y in grid.indices) {
        for (x in grid[0].indices) {
            if (grid[y][x] == target) {
                return Point(x, y)
            }
        }
    }
    error("target not found in grid")
}