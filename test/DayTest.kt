import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.DynamicTest.dynamicTest
import org.junit.jupiter.api.TestFactory

/**
 * Checks a [Day] against the puzzle's sample cases. Each `sample to expected` pair runs as its own test.
 *
 * ```
 * class Day04Test : DayTest(
 *     Day04,
 *     part1 = listOf("""
 *         ...
 *         """ to 42),
 * )
 * ```
 *
 * Samples go through `trimIndent()`, so raw strings can be indented to match the code. Answers are
 * compared by `toString()`, so an expected `42` matches a solution that returns `42L` or `"42"`.
 */
abstract class DayTest(
    private val day: Day,
    private val part1: Samples,
    private val part2: Samples = emptyList(),
) {
    @TestFactory
    fun `part 1`() = samples(part1, day::part1)

    @TestFactory
    fun `part 2`() = samples(part2, day::part2)

    private fun samples(cases: Samples, solve: (String) -> Any): List<DynamicTest> =
        cases.mapIndexed { i, (sample, expected) ->
            dynamicTest("sample ${i + 1}") {
                assertEquals(expected.toString(), solve(sample.trimIndent()).toString())
            }
        }
}

typealias Samples = List<Pair<String, Any>>