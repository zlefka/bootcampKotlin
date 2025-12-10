import kotlin.math.pow
import kotlin.math.sqrt


fun main() {
    val answer = start()
    println(answer)
}

fun start(): String {
    val x1 = readCoordinate()
    val y1 = readCoordinate()
    val x2 = readCoordinate()
    val y2 = readCoordinate()
    val x3 = readCoordinate()
    val y3 = readCoordinate()

    val answer: String = when {
        !checkIsTriangle(x1, y1, x2, y2, x3, y3) -> "It's not a triangle"
        else -> "Perimeter: ${countPerimeter(x1, y1, x2, y2, x3, y3)}"
    }
    return answer
}

fun checkIsTriangle(x1: Double, y1: Double, x2: Double, y2: Double, x3: Double, y3: Double): Boolean {
    val arePointsDifferent = !(x1 == x2 && y1 == y2) &&
            !(x1 == x3 && y1 == y3) &&
            !(x2 == x3 && y2 == y3)
    val areNotCollinear = (x2 - x1) * (y3 - y1) != (x3 - x1) * (y2 - y1)
    return areNotCollinear && arePointsDifferent
}

fun countPerimeter(x1: Double, y1: Double, x2: Double, y2: Double, x3: Double, y3: Double): String {
    val sideAB = sqrt((x2 - x1).pow(2) + (y2 - y1).pow(2))
    val sideBC = sqrt((x3 - x2).pow(2) + (y3 - y2).pow(2))
    val sideCA = sqrt((x1 - x3).pow(2) + (y1 - y3).pow(2))
    val perimeter = sideAB + sideBC + sideCA
    return "%.3f".format(perimeter)
}

fun readCoordinate(): Double {
    while (true) {
        try {
            return readln().toDouble()
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}

