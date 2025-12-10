fun main() {
    val timeInSec = input()
    if (timeInSec >= 0) {
        val resultTime = calculateFormatTime(timeInSec)
        output(resultTime)
    } else {
        println("Incorrect time")
    }
}

fun input(): Int {
    while (true) {
        try {
            return readln().toInt()
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}

fun calculateFormatTime(timeInSec: Int): String {
    val hours = timeInSec / 3600
    val minutes = (timeInSec % 3600) / 60
    val seconds = timeInSec % 60

    return String.format("%02d:%02d:%02d", hours, minutes, seconds)
}

fun output(resultTime: String) {
    println(resultTime)
}