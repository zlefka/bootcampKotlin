fun main() {
    startProgram()
}

fun startProgram() {
    val count = readln().toInt()
    if (count <= 0) {
        println("Input error. Size <= 0")
    } else {
        val numbers = readNumbers(count)
        if (numbers.any { it < 0 }) {
            val arithmeticMean = countNegativeArithmeticMean(numbers)
            outputResult(arithmeticMean)
        } else {
            println("There are no negative elements")
        }
    }
}

fun readNumbers(count: Int): List<Int> {
    while (true) {
        try {
            val numbers = readln().split(" ").map { it.toInt() }
            if (numbers.size == count) return numbers
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}

fun countNegativeArithmeticMean(numbers: List<Int>): Double {
    var counter = 0
    var sumNegativeNumbers = 0

    for (i in numbers) {
        if (i < 0) {
            sumNegativeNumbers += i
            counter += 1
        }
    }
    val negativeArithmeticMean: Double = sumNegativeNumbers.toDouble() / counter

    return negativeArithmeticMean
}

fun outputResult(arithmeticMean: Double) {
    println(String.format("%.1f", arithmeticMean))
}
