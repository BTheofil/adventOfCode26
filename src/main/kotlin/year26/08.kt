package year26

fun main() {
    part1()
}

private fun part1() {
    var seed = "hgvrmpqj"
    val passwordStart = 1557
    val passwordLength = 16

    val starter = seed[0]
    seed += starter

    var round = 1
    while (seed.length <= passwordLength + passwordStart) {

        var part = seed.subSequence(startIndex = round, endIndex = round * 2 + 1)
        part = part.reversed()

        seed += part

        round++
    }

    val sol = seed.subSequence(startIndex = passwordStart - 1, endIndex = passwordStart + passwordLength - 1)

    println(sol)
}