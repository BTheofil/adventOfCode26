package year26

fun main() {
    readFileLines("07.txt").forEach { line ->
        val parts = line.split("is")
        val info = parts[0].trim()

        val detail = when (parts[1].drop(1).first()) {
            'a' -> {
                val cords = parts[1].replace(" at ", "").split(",")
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

        instructions[info] = detail
    }

    part1()
    part2()
}

sealed interface Detail {
    data class Exactly(val x: Int, val y: Int) : Detail
    data class From(val where: String, val x: Int, val y: Int) : Detail
    data class Between(val pointA: String, val pointB: String) : Detail
}

data class Point(
    val x: Int,
    val y: Int
)

private val instructions = mutableMapOf<String, Detail>()

private fun part1() =
    println(calculatePoint("SHOVEL"))

private fun part2() {
    val pointName = "X"
    if (instructions[pointName] == null) {

    }
}

private fun calculatePoint(pointName: String): Point =
    when (val detail = instructions[pointName]!!) {
        is Detail.Between -> {
            val pointA = calculatePoint(detail.pointA)
            val pointB = calculatePoint(detail.pointB)
            Point(
                x = (pointA.x + pointB.x) / 2,
                y = (pointA.y + pointB.y) / 2,
            )
        }

        is Detail.Exactly -> Point(detail.x, detail.y)

        is Detail.From -> {
            val point = calculatePoint(detail.where)
            Point(
                x = detail.x + (point.x),
                y = detail.y + (point.y),
            )
        }
    }
