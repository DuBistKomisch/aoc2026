import Instruction.At
import Instruction.From
import Instruction.Between
import Instruction.Opposite
import io.github.bartlomiejkrawczyk.linearsolver.expression.NumericVariable
import io.github.bartlomiejkrawczyk.linearsolver.solve

fun main() = Day07.solve()

object Day07 : Day {
    override fun part1(input: String): String {
        val instructions = parse(input)
        val determined = determine(instructions)
        val shovel = determined.getValue("SHOVEL")
        return "${shovel.x},${shovel.y}"
    }

    override fun part2(input: String): String {
        val solution = solve {
            val variables = mutableMapOf<String, NumericVariable>()
            fun varFor(location: String, subscript: String) = variables.computeIfAbsent("${location}_${subscript}") { numVar(it) }
            input.lines().forEach { line ->
                val terms = line.split(' ')
                val location = terms[0]
                // A is at 10606,13707
                if (terms[2] == "at") {
                    val coords = terms[3].split(",")
                    varFor(location, "x") eq coords[0].toInt()
                    varFor(location, "y") eq coords[1].toInt()
                }
                // B is +17,-161 from A
                if (terms[3] == "from") {
                    val coords = terms[2].split(",")
                    varFor(location, "x") eq varFor(terms[4], "x") + coords[0].toInt()
                    varFor(location, "y") eq varFor(terms[4], "y") + coords[1].toInt()
                }
                // D is between E and B
                if (terms[2] == "between") {
                    2 * varFor(location, "x") eq varFor(terms[3], "x") + varFor(terms[5], "x")
                    2 * varFor(location, "y") eq varFor(terms[3], "y") + varFor(terms[5], "y")
                }
            }
            min { varFor("X", "x") }
        }
        return "${solution["X_x"].integerValue},${solution["X_y"].integerValue}"
    }
}

private fun parse(input: String): Map<String, Set<Instruction>> = buildMap<String, MutableSet<Instruction>> {
    input.lines().forEach { line ->
        val terms = line.split(' ')
        val location = terms[0]
        if (terms[2] == "at") {
            val coords = terms[3].split(",")
            val point = Point(coords[0].toInt(), coords[1].toInt())
            getOrPut(location) { mutableSetOf() }.add(At(point))
        }
        if (terms[3] == "from") {
            val coords = terms[2].split(",")
            val offset = Point(coords[0].toInt(), coords[1].toInt())
            val from = terms[4]
            getOrPut(location) { mutableSetOf() }.add(From(offset, from))
            getOrPut(from) { mutableSetOf() }.add(From(-offset, location))
        }
        if (terms[2] == "between") {
            val a = terms[3]
            val b = terms[5]
            getOrPut(location) { mutableSetOf() }.add(Between(a, b))
            getOrPut(a) { mutableSetOf() }.add(Opposite(b, location))
            getOrPut(b) { mutableSetOf() }.add(Opposite(a, location))
        }
    }
}

private fun determine(instructions: Map<String, Set<Instruction>>): Map<String, Point> = buildMap {
    while (instructions.isNotEmpty()) {
        var added = 0
        location@ for ((location, options) in instructions) {
            if (location in this) continue
            for (instruction in options) {
                val value = when (instruction) {
                    is At -> instruction.point
                    is From -> this[instruction.from]?.plus(instruction.offset)
                    is Between -> this[instruction.b]?.let { this[instruction.a]?.plus(it)?.div(2) }
                    is Opposite -> this[instruction.from]?.let {
                        this[instruction.around]?.times(2)?.minus(it)
                    }
                }
                if (value != null) {
                    this[location] = value
                    added++
                    continue@location
                }
            }
        }
        if (added == 0) {
            return this
        }
    }
}

private sealed interface Instruction {
    data class At(val point: Point) : Instruction
    data class From(val offset: Point, val from: String) : Instruction
    data class Between(val a: String, val b: String) : Instruction
    data class Opposite(val from: String, val around: String) : Instruction
}
