fun main() {
    startSorting()
}

fun startSorting() {
    val count = readln().toInt()
    if (count <= 0) {
        println("Input error. Size <= 0")
    } else {
        val numbers: MutableList<Double> = readInput(count)
        val sortedNumbers: MutableList<Double> = sortNumbers(numbers)
        printSorted(sortedNumbers)
    }
}

fun readInput(count: Int): MutableList<Double> {
    while (true) {
        try {
            val numbers: MutableList<Double> = readln().split(" ").map { it.toDouble() }.toMutableList()
            if (numbers.size == count) return numbers
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}

fun sortNumbers(numbers: MutableList<Double>): MutableList<Double> {
    for (number in numbers.indices) {
        var minIndex = number

        for (nextNumber in number + 1 until numbers.size) {
            if (numbers[nextNumber] < numbers[minIndex]) {
                minIndex = nextNumber
            }
        }
        val temp = numbers[number]
        numbers[number] = numbers[minIndex]
        numbers[minIndex] = temp
    }
    return numbers
}

fun printSorted(sortedNumbers: MutableList<Double>) {
    println(sortedNumbers.joinToString(" "))
}