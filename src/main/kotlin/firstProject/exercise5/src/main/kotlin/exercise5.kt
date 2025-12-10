fun main() {
    startSearching()
}

fun startSearching() {
    val count = readln().toInt()
    if (count <= 0) {
        println("Input error. Size <= 0")
    } else {
        val numbers = readList(count)
        val match = findMatchedNumbers(numbers)
        if (match.isEmpty()) {
            println("There are no such elements")
        } else printResult(match)
    }
}

fun readList(count: Int): List<Int> {
    while (true) {
        try {
            val numbers = readln().split(" ").map { it.toInt() }
            if (numbers.size == count) return numbers
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}

fun findMatchedNumbers(numbers: List<Int>): List<Int> {
    val newList = mutableListOf<Int>()
    for (i in numbers) {
        val number = i.toString()
        val firstDigit = if (i < 0) number[1] else number[0]
        val lastDigit = number.last()
        if (firstDigit == lastDigit) newList.add(i)
    }
    return newList
}

fun printResult(match: List<Int>) {
    println(match.joinToString(" "))
}