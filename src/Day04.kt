fun main() = Day04.solve()

object Day04 : Day {
    override fun part1(input: String): Int =
        input.lines().sumOf(::leastPeriod)

    override fun part2(input: String): Int =
        leastPeriod(input.lines().joinToString(""))
}

private fun leastPeriod(line: String): Int = (1..line.length).first { size -> hasPeriod(line, size) }

private fun hasPeriod(line: String, size: Int): Boolean {
    val pattern = line.take(size).toCharArray()
    line.chunked(size).drop(1).forEach { chunk ->
        chunk.forEachIndexed { i, c ->
            if (pattern[i] == WILDCARD) {
                pattern[i] = c
            } else if (c != WILDCARD && pattern[i] != c) {
                return false
            }
        }
    }
    return true
}

private const val WILDCARD = '?'