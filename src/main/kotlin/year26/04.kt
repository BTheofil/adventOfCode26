package year26

fun main() {
    part1()
}

private fun part1() {

    var instructions = 0

    readFileLines("04.txt").forEach { barcode ->
        var p = 1
        while (p <= barcode.length) {
            if (isValidLength(barcode = barcode, p = p)) break
            p++
        }

        instructions += p
    }

    print(instructions)
}

private fun isValidLength(barcode: String, p: Int): Boolean {
    val slots = CharArray(p) { '?' }

    barcode.forEachIndexed { index, color ->
        val slotIndex = index % p

        when {
            color == '?' -> Unit
            slots[slotIndex] == '?' -> {
                slots.set(index = slotIndex, value = color)
            }

            slots[slotIndex] != color -> {
                return false
            }
        }
    }

    return true
}