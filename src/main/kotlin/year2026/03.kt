package year2026

fun main() {
    part1()
}

data class Tree(
    val x: Int,
    val y: Int
)

private fun part1() {
    val trees = mutableListOf<Tree>()
    val parks = mutableListOf<List<Tree>>()

    readFileLines("03.txt").forEachIndexed { y, line ->
        line.forEachIndexed { x, ch ->
            if (ch == '#') {
                trees.add(Tree(x = x, y = y))
            }
        }
    }

    val maxX = trees.maxOf { it.x }
    val maxY = trees.maxOf { it.y }

    trees.forEach { currentTree ->
        val originalX = currentTree.x
        val originalY = currentTree.y
        var iteration = 1
        while (iteration <= maxX || iteration <= maxY) {
            if (trees.find { tree -> tree.x == originalX + iteration && tree.y == originalY } != null &&
                trees.find { tree -> tree.x == originalX && tree.y == originalY + iteration } != null &&
                trees.find { tree -> tree.x == originalX + iteration && tree.y == originalY + iteration } != null
            ) {
                parks.add(
                    listOf(
                        Tree(originalX, originalY),
                        Tree(originalX + iteration, originalY),
                        Tree(originalX, originalY + iteration),
                        Tree(originalX + iteration, originalY + iteration)
                    )
                )
            }
            iteration++
        }
    }

    print(parks.size)
}