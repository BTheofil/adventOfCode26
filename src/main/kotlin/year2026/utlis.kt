package year2026

import kotlin.io.path.Path
import kotlin.io.path.readLines

fun readFileLines(fileName: String): List<String> = Path("src/main/resources/year26/$fileName").readLines()