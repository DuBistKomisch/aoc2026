import java.io.File

fun main() {
    val input = File("input/d02").readText()

    println(part1("roygbv"))
    println(part1("vbgyor"))
    println(part1("vvvvvv"))
    println(part1(input))
    println(part2("rybryb"))
    println(part2("vrvbvg"))
    println(part2("groovyyoyo"))
    println(part2("roygbvroygbvroygbv"))
    println(part2(input))
}

private const val waypoints = "roygbv"

private fun distance(from: Char, to: Char): Int {
    val diff = waypoints.indexOf(to) - waypoints.indexOf(from)
    return if (diff <= 0) diff + waypoints.length else diff
}

private fun part1(input: String): Int =
    ("r" + input.trim()).zipWithNext(::distance).sum()

private fun part2(input: String): Int {
    val counts = input.trim().groupingBy { it }.eachCount()
    val options = counts.keys.toMutableSet()
    var current = 'r'
    var total = 0
    while (options.isNotEmpty()) {
        val next = options.maxBy { distance(current, it) }
        options -= next
        total += distance(current, next)
        total += waypoints.length * (counts.getValue(next) - 1)
        current = next
    }
    return total
}
