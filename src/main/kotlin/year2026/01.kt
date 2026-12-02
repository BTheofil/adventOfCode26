package year2026

fun main() {
    //part1()
    part2()
}

private fun part1() {
    val lines = readFileLines("01.txt")

    val groupedList = lines.groupingBy { it }
        .eachCount()
        .toList()
        .sortedBy { (_, i) -> i }
        .sortedByDescending { (_, i) -> i }
        .take(3)

    println(groupedList[0].first.toInt() * groupedList[1].first.toInt() * groupedList[2].first.toInt())
}

private fun part2() {
    val lines = readFileLines("01.txt")

    val groupedList = lines.groupingBy { it }
        .eachCount()
        .toList()
        .sortedBy { (_, i) -> i }
        .take(3)

    println(groupedList[0].first.toInt() * groupedList[1].first.toInt() * groupedList[2].first.toInt())
}
