private const val SAMPLE = """
    7-8
    6-9,8
    1-4,6
    5-7,6,2
    9-2,4
    3-1
    8-3
    """

class Day06Test : DayTest(
    Day06(
        Point(11, 20),
        Point(10, 22),
        Point(12, 20),
        7,
    ),
    part1 = listOf(
        SAMPLE to 6,
    ),
    part2 = listOf(
        SAMPLE to "12,22",
    ),
)
