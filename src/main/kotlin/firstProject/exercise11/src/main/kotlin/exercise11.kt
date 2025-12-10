import kotlin.math.abs

fun main() {
    startEx()
}

fun startEx() {
    var firstNumber = 0
    var secondNumber = 0

    while (true) {
        try {
            val input = readln().split(" ")
            firstNumber = input[0].toInt()
            secondNumber = input[1].toInt()
            break
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }

    val result = firstNumber.countGCD(secondNumber)

    println(result)
}

fun Int.countGCD(number: Int): Int {
    var first = abs(this)
    var second = abs(number)
    while (second != 0) {
        val temp = second
        second = first % second
        first = temp
    }
    return first
}