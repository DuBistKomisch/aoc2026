import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.time.DurationUnit
import kotlin.time.measureTimedValue

/**
 * One day's puzzle. Implement it as an `object` named `DayNN`, plus a one-line entry point:
 *
 * ```
 * fun main() = Day04.solve()
 *
 * object Day04 : Day {
 *     override fun part1(input: String): Int = ...
 * }
 * ```
 *
 * If the puzzle has parameters that differ between the sample and the real input (a target, a step count, ...),
 * make it a `data class` with them as its properties instead. `main` passes the real values, and its test the
 * sample's:
 *
 * ```
 * fun main() = Day06(target = 2026).solve()
 *
 * data class Day06(val target: Int) : Day {
 *     ...
 * }
 *
 * class Day06Test : DayTest(Day06(target = 7), ...)
 * ```
 *
 * Inputs are passed without trailing whitespace, so solutions don't need to `trim()` them.
 */
interface Day {
    fun part1(input: String): Any

    fun part2(input: String): Any = TODO("Part 2")

    /** Runs both parts against `input/dNN` and prints each answer with how long it took. */
    fun solve() {
        val input = Path("input/d${javaClass.simpleName.removePrefix("Day")}").readText().trimEnd()
        timed("Part 1") { part1(input) }
        timed("Part 2") { part2(input) }
    }
}

private fun timed(label: String, block: () -> Any) {
    val (answer, duration) = measureTimedValue(block)
    println("$label (${duration.toString(DurationUnit.MILLISECONDS, 3)}): $answer")
}
