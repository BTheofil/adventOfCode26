package year26

data class Light(
    val id: Int,
    val x: Int,
    val y: Int
)

fun main() {
    val lights = mutableMapOf<Int, Set<Int>>()

    readFileLines("06.txt").forEach { line ->
        val parts = line.split('-')
        val connections = parts[1].split(',')
        val lightId = parts[0].toInt()

        lights.put(
            key = lightId,
            value = lights.get(lightId).orEmpty() + connections.map { it.toInt() }.toSet()
        )

        connections.forEach { light ->
            if (lights.containsKey(light.toInt())) {
                val alreadyConnections = lights.get(light.toInt())
                lights.put(
                    key = light.toInt(),
                    value = alreadyConnections!! + lightId
                )
            } else {
                lights.put(
                    key = light.toInt(),
                    value = setOf(lightId)
                )
            }
        }
    }

    part1(lights)
}

private fun part1(lights: Map<Int, Set<Int>>) {
    var changeLights = lights.toMap()
    while (changeLights.size != 1) {
        changeLights = findAllOutsider(changeLights)
    }

    println(changeLights.keys)
}

private fun part2(lights: Map<Int, Set<Int>>) {

}

private fun findAllOutsider(remainingLights: Map<Int, Set<Int>>): Map<Int, Set<Int>> {
    val corners = remainingLights.filter { it.value.size == 2 }
    val outsiders = mutableSetOf<Int>()

    val startCorner = corners.keys.first()
    outsiders.add(startCorner)
    var currentLight = startCorner
    var foundNextLight = true

    while (foundNextLight) {
        foundNextLight = false
        val currentNeighbours = remainingLights[currentLight]!!

        for (possibleNext in currentNeighbours) {
            if (remainingLights[possibleNext]!!.size in 2..3 &&
                possibleNext !in outsiders
            ) {
                outsiders.add(possibleNext)
                currentLight = possibleNext
                foundNextLight = true
                break
            }
        }
    }

    return remainingLights
        .filterNot { it.key in outsiders }
        .mapValues { it.value - outsiders }
}
