package year2026

fun main() {
    part1()
}

data class Waypoint(
    val name: Char,
    val distance: Int
)

private fun part1() {
    val waypoints = listOf(
        Waypoint('r', 0),
        Waypoint('o', 1),
        Waypoint('y', 2),
        Waypoint('g', 3),
        Waypoint('b', 4),
        Waypoint('v', 5),
    )

    var distance = 0
    var currentPoint = Waypoint('r', 0)
    readFileLines("02.txt").first().forEach { char ->
        val nextWaypoint = waypoints.find { it.name == char }
        if (nextWaypoint!!.distance > currentPoint.distance) {
            distance += nextWaypoint.distance - currentPoint.distance
            currentPoint = nextWaypoint
        } else {
            distance += (6 - currentPoint.distance) + nextWaypoint.distance
            currentPoint = nextWaypoint
        }
    }

    println(distance)
}
