fun main() = Day01.solve()

object Day01 : Day {
    override fun part1(input: String): Int = productOfTop3(input, true)

    override fun part2(input: String): Int = productOfTop3(input, false)
}

private fun productOfTop3(input: String, mostCommon: Boolean): Int {
    val byCount = input
        .lines()
        .map { it.toInt() }
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedBy { it.value }
    val ordered = if (mostCommon) byCount.asReversed() else byCount
    return ordered.take(3).map { it.key }.reduce(Int::times)
}
