private const val SAMPLE = """
    Seed: abcde
    Password start: 60
    Password length: 8
    """

class Day08Test : DayTest(
    Day08,
    part1 = listOf(
        SAMPLE to "dceacbed",
    ),
    part2 = listOf(
        SAMPLE to "edebcaac",
    ),
)
