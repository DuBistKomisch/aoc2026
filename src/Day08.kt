import kotlin.math.sqrt

fun main() = Day08.solve()

object Day08 : Day {
    override fun part1(input: String): String {
        val (seed, start, end) = parse(input)
        val extension = StringBuilder(seed)
        var step = 1
        while (extension.length < end) {
            extension.append(extension.substring(step - 1, step * 2 - 1).reversed())
            step++
        }
        return extension.substring(start.toInt(), end.toInt())
    }

    override fun part2(input: String): String {
        val (seed, start, end) = parse(input)
        val seedLength = seed.length.toLong()
        return (start..<end).joinToString("") {
            seed[origin(OFFSET + it, seedLength).toInt()].toString()
        }
    }
}

private fun parse(input: String): Triple<String, Long, Long> {
    val (seed, start, length) = input.lines().map { it.substringAfter(": ") }
    return Triple(seed, start.toLong() - 1, start.toLong() - 1 + length.toLong())
}

const val OFFSET = 100_000_000_000_000L

private tailrec fun origin(position: Long, seedLength: Long): Long {
    if (position < seedLength) return position
    val step = stepFor(seedLength, position)
    val into = position - startFor(seedLength, step)
    return origin(step * 2 - 2 - into, seedLength)
}

// find n for 0.5n^2 + 0.5n + l = i, i.e. triangular root, but +0.5 instead of -0.5 to round up
private fun stepFor(seedLength: Long, position: Long): Long =
    (sqrt(2 * position - 2 * seedLength + 0.25) + 0.5).toLong()

// 0.5n^2 + 0.5n + l, i.e. triangular number, but for the previous n
private fun startFor(seedLength: Long, step: Long): Long =
    (step * step - step) / 2 + seedLength