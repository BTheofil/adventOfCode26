package year26

fun main() {
    part1()
}

sealed interface Button {
    data object BKSP : Button
    data object OCT : Button
    data class Number(val value: Int) : Button
    data class Multiply(val value: Int) : Button
    data class Divide(val value: Int) : Button
    data class Replace(val from: Int, val to: Int) : Button
}

private fun part1() {
    val instructions = readFileLines("05.txt").first()
    val buttons = instructions.split(" ").map { raw ->
        val b = raw.removeSurrounding("[", "]")
        when {
            b == "bksp" -> Button.BKSP
            b == "oct" -> Button.OCT
            b.startsWith("*") -> Button.Multiply(b.drop(1).toInt())
            b.startsWith("/") -> Button.Divide(b.drop(1).toInt())
            "->" in b -> b.split("->").let { (from, to) -> Button.Replace(from.toInt(), to.toInt()) }
            else -> Button.Number(b.toInt())
        }
    }

    var current = setOf(0L)
    val reachable = mutableSetOf(0L)

    repeat(3) {
        current = current.flatMap { v -> buttons.map { press(v, it) } }.toSet()
        reachable += current
    }

    println(reachable.sum())
}

private fun press(value: Long, button: Button): Long = when (button) {
    is Button.Number -> if (value == 0L) {
        button.value.toLong()
    } else {
        "$value${button.value}".toLong()
    }

    is Button.Multiply -> value * button.value
    is Button.Divide -> value / button.value
    is Button.Replace -> value.toString().replace(button.from.toString(), button.to.toString()).toLong()
    Button.OCT -> value.toString(8).toLong()
    Button.BKSP -> value / 10
}