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

        instructions.add(Pair(info, detail))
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

private val instructions = mutableListOf<Pair<String, Detail>>()
private val knownPoints = mutableMapOf<String, Point>()

private fun part1() =
    println(calculatePoint("SHOVEL"))

private fun part2() {
    val allExactly = instructions.filter { it.second is Detail.Exactly }.map {
        it.first to Point(
            x = (it.second as Detail.Exactly).x,
            y = (it.second as Detail.Exactly).y,
        )
    }
    knownPoints += allExactly

    while (true) {
        val knownPointsSizeBefore = knownPoints.size
        calculateFromTypes()
        calculateBetweenTypes()
        if (knownPoints.size == knownPointsSizeBefore) break
    }

    println(knownPoints["X"])
}

private fun calculateFromTypes() {
    val whereMissing = instructions.filter { (name, detail) ->
        detail is Detail.From &&
                !knownPoints.keys.contains(detail.where) &&
                knownPoints.keys.contains(name)
    }

    whereMissing.forEach { (name, detail) ->
        val knownPoint = knownPoints[name]!!
        val fromDetail = (detail as Detail.From)

        knownPoints[fromDetail.where] = Point(
            x = knownPoint.x - fromDetail.x,
            y = knownPoint.y - fromDetail.y
        )
    }

    val nameMissing = instructions.filter { (name, detail) ->
        detail is Detail.From &&
                !knownPoints.keys.contains(name) &&
                knownPoints.keys.contains(detail.where)
    }

    nameMissing.forEach { (name, detail) ->
        val fromDetail = (detail as Detail.From)
        val knownPoint = knownPoints[fromDetail.where]!!

        knownPoints[name] = Point(
            x = knownPoint.x + fromDetail.x,
            y = knownPoint.y + fromDetail.y
        )
    }
}

private fun calculateBetweenTypes() {
    val nameMissing = instructions.filter { (name, detail) ->
        detail is Detail.Between &&
                !knownPoints.containsKey(name) &&
                knownPoints.containsKey(detail.pointA) &&
                knownPoints.containsKey(detail.pointB)
    }

    nameMissing.forEach { (name, detail) ->
        val betweenType = (detail as Detail.Between)
        val knownPointA = knownPoints[betweenType.pointA]!!
        val knownPointB = knownPoints[betweenType.pointB]!!

        knownPoints[name] = Point(
            x = (knownPointA.x + knownPointB.x) / 2,
            y = (knownPointA.y + knownPointB.y) / 2,
        )
    }

    val pointAMissing = instructions.filter { (name, detail) ->
        detail is Detail.Between &&
                !knownPoints.containsKey(detail.pointA) &&
                knownPoints.containsKey(name) &&
                knownPoints.containsKey(detail.pointB)
    }
    val pointBMissing = instructions.filter { (name, detail) ->
        detail is Detail.Between &&
                !knownPoints.containsKey(detail.pointB) &&
                knownPoints.containsKey(name) &&
                knownPoints.containsKey(detail.pointA)
    }

    pointAMissing.forEach { (name, detail) ->
        val betweenType = (detail as Detail.Between)
        val knownName = knownPoints[name]!!
        val knownPointB = knownPoints[betweenType.pointB]!!

        knownPoints[betweenType.pointA] = Point(
            x = 2 * knownName.x - knownPointB.x,
            y = 2 * knownName.y - knownPointB.y,
        )
    }
    pointBMissing.forEach { (name, detail) ->
        val betweenType = (detail as Detail.Between)
        val knownName = knownPoints[name]!!
        val knownPointA = knownPoints[betweenType.pointA]!!

        knownPoints[betweenType.pointB] = Point(
            x = 2 * knownName.x - knownPointA.x,
            y = 2 * knownName.y - knownPointA.y,
        )
    }
}

private fun calculatePoint(pointName: String): Point =
    when (val detail = instructions.find { it.first == pointName }!!.second) {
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
