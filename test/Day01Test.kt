private const val SAMPLE = """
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
    """

class Day01Test : DayTest(
    Day01,
    part1 = listOf(SAMPLE to 186276),
    part2 = listOf(SAMPLE to 193050),
)
