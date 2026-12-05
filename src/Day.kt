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
