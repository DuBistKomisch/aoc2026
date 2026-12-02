import java.io.File

fun main() {
    val sample = """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
    """.trimIndent()

    val input = File("input/d01").readText()

    println(part1(sample))
    println(part2(sample))
    println(part1(input))
    println(part2(input))
}

private fun part1(input: String): Int = productOfTop3(input, true)

private fun part2(input: String): Int = productOfTop3(input, false)

private fun productOfTop3(input: String, reversed: Boolean): Int =
    input.trim()
        .lines()
        .map { it.toInt() }
        .groupingBy { it }
        .eachCount()
        .entries
        .let { if (reversed) it.sortedByDescending { e -> e.value } else it.sortedBy { e -> e.value } }
        .take(3)
        .map { it.key }
        .reduce(Int::times)