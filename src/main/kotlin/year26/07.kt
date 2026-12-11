package year26

fun main() {
    part1()
}

data class Instruction(
    val mainPoint: String,
    val detail: Detail
)

sealed interface Detail {
    data class Exactly(val x: Int, val y: Int) : Detail
    data class From(val where: String, val x: Int, val y: Int) : Detail
    data class Between(val pointA: String, val pointB: String) : Detail
}

private fun part1() {
    val instructions = mutableListOf<Instruction>()

    readFileLines("07-test.txt").forEach { line ->
        val parts = line.split("is")
        val info = parts[0]

        val detail = when (parts[1].drop(1).first()) {
            'a' -> {
                val cords = parts[1].dropWhile { !it.isDigit() }.split(",")
                Detail.Exactly(x = cords[0].toInt(), y = cords[1].toInt())
            }

            '+', '-' -> {
                val cords = parts[1].drop(1).dropLastWhile { !it.isDigit() }.split(",")
                val from = parts[1].split(" ").last()
                Detail.From(
                    where = from,
                    x = cords[0].toInt(),
                    y = cords[1].toInt()
                )
            }

            else -> {
                val details = parts[1].split(" ")
                Detail.Between(
                    pointA = details[2],
                    pointB = details.last()
                )
            }
        }

        instructions.add(
            Instruction(
                mainPoint = info,
                detail = detail
            )
        )
    }

    println(instructions)
}