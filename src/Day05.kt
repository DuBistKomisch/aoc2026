fun main() = Day05.solve()

object Day05 : Day {
    override fun part1(input: String): Int {
        val buttons = input.split(" ").map(Button::parse)
        val seen = mutableSetOf(0)
        val queue = ArrayDeque(listOf(0 to 0))
        while (queue.isNotEmpty()) {
            val (presses, value) = queue.removeFirst()
            for (button in buttons) {
                val next = button.press(value)
                seen.add(next)
                if (presses < 2) queue.add(presses + 1 to next)
            }
        }
        return seen.sum()
    }

    override fun part2(input: String): Int {
        val buttons = input.split(" ").map(Button::parse)
        val seen = mutableSetOf(0)
        val queue = ArrayDeque(listOf(0))
        while (queue.isNotEmpty()) {
            val value = queue.removeFirst()
            for (button in buttons) {
                val next = button.press(value)
                if (next < 10_000 && seen.add(next)) queue.add(next)
            }
        }
        return seen.sum()
    }
}

private sealed interface Button {
    data class Append(val digit: Int) : Button
    data class Multiply(val digit: Int) : Button
    data class Divide(val digit: Int) : Button
    data class Substitute(val from: Char, val to: Char) : Button
    data object Octal : Button
    data object Backspace : Button

    fun press(value: Int): Int = when (this) {
        is Append -> value * 10 + digit
        is Multiply -> value * digit
        is Divide -> value / digit
        is Substitute -> value.toString().replace(from, to).toInt()
        Octal -> value.toString(8).toInt()
        Backspace -> value / 10
    }

    companion object {
        fun parse(text: String): Button {
            val label = text.removeSurrounding("[", "]")
            return when {
                label == "oct" -> Octal
                label == "bksp" -> Backspace
                label.startsWith('*') -> Multiply(label[1].digitToInt())
                label.startsWith('/') -> Divide(label[1].digitToInt())
                "->" in label -> Substitute(label.first(), label.last())
                else -> Append(label.single().digitToInt())
            }
        }
    }
}