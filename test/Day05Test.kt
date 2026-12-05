private const val SAMPLE = "[9] [*9] [/2] [1->9] [oct] [bksp]"

class Day05Test : DayTest(
    Day05,
    part1 = listOf(
        SAMPLE to 4268,
    ),
    part2 = listOf(
        SAMPLE to 35332647,
    ),
)
