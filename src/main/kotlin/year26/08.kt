package year26

fun main() {
    //part1()
    part2()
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

data class SeedCharInfo(
    val ch: Char,
    val position: Long
)

private fun part2() {
    val seed = "hgvrmpqj"
    val passwordStart = 1557 + 100000000000000
    val passwordLength = 16

    repeat(passwordLength) {
        var position = passwordStart - 1 + it
        while (position >= seed.length) {
            position = source(anyPosition = position, seedLength = seed.length)
        }
        print(seed[position.toInt()])
    }
}

private fun source(anyPosition: Long, seedLength: Int): Long {
    var withoutStarterLength = anyPosition - seedLength
    var round = 1L

    while (withoutStarterLength >= round) {
        withoutStarterLength -= round
        round++
    }

    val lastBlockIndex = 2 * round - 2
    return lastBlockIndex - withoutStarterLength
}