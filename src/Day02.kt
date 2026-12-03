fun main() = Day02.solve()

object Day02 : Day {
    override fun part1(input: String): Int =
        (START + input).zipWithNext(::distance).sum()

    override fun part2(input: String): Int {
        val counts = input.groupingBy { it }.eachCount()
        val options = counts.keys.toMutableSet()
        var current = START
        var total = 0
        while (options.isNotEmpty()) {
            val next = options.maxBy { distance(current, it) }
            options -= next
            total += distance(current, next) + WAYPOINTS.length * (counts.getValue(next) - 1)
            current = next
        }
        return total
    }
}

private const val WAYPOINTS = "roygbv"
private const val START = WAYPOINTS[0]

private fun distance(from: Char, to: Char): Int {
    val diff = WAYPOINTS.indexOf(to) - WAYPOINTS.indexOf(from)
    return if (diff <= 0) diff + WAYPOINTS.length else diff
}
