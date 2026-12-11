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

    //part1(lights)
    part2(lights)
}

private fun part1(lights: Map<Int, Set<Int>>) {
    var changeLights = lights.toMap()
    while (changeLights.size != 1) {
        changeLights = findAllOutsider(changeLights)
    }

    println(changeLights.keys)
}

private fun part2(originalLights: Map<Int, Set<Int>>) {
    val corners = originalLights.filter { it.value.size == 2 }

    val rows = mutableSetOf<Light>()

    val startCorner = corners.keys.first()
    var x = 0
    var y = 0
    rows.add(Light(startCorner, x, y))

    var currentLight = startCorner

    //menjünk végig az első soron mert még nincs ismert
    var isOtherCorner = false
    while (!isOtherCorner) {
        val neighbours = originalLights[currentLight]!!

        for (possibleNextLight in neighbours) {
            if (originalLights[possibleNextLight]!!.size == 3 &&
                possibleNextLight !in rows.map { it.id }
            ) {
                currentLight = possibleNextLight
                x++
                rows.add(Light(currentLight, x, y))
                break
            }
            if (originalLights[possibleNextLight]!!.size == 2 &&
                possibleNextLight !in rows.map { it.id }
            ) {
                currentLight = possibleNextLight
                x++
                rows.add(Light(currentLight, x, y))
                isOtherCorner = true
                break
            }
        }
    }

    y++
    x = 0

    //csak azokat keressük meg ahol még nem ismert a Light ez pontosan csak 1db lesz
    while (rows.size < originalLights.size) {
        val lightAbove = rows.find { it.x == x && it.y == y - 1 }
        if (lightAbove == null) {
            y++
            x = 0
            continue
        }

        originalLights[lightAbove.id]!!.forEach { connection ->
            if (connection !in rows.map { it.id }) {
                rows.add(Light(connection, x, y))
                x++
            }
        }
    }

    //kordináta számitás
    val one = rows.find { it.id == 1 }
    val two = rows.find { it.id == 2 }
    val three = rows.find { it.id == 3 }

    val otherOne = Light(1, 47,30)
    val otherTwo = Light(2, 29,59)
    val otherThree = Light(3, 56,35)

    val target = rows.find { it.id == 2026 }

    // 1 -> 2026
    val dx = target!!.x - one!!.x
    val dy = target.y - one.y

    val solutionX = otherOne.x - dx
    val solutionY = otherOne.y + dy

    println("X - $solutionX Y - $solutionY")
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
