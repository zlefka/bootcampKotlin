fun main() {
    val ordinalNumber = inputNum()
    if (ordinalNumber in 0..46) {
        val fibbonachi = countFibbonachi(ordinalNumber)
        outputNum(fibbonachi)
    } else println("Too large n")
}

fun inputNum(): Int {
    while (true) {
        try {
            return readln().toInt()
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}

fun countFibbonachi(ordinalNumber: Int): Int {
    return if (ordinalNumber <= 1) ordinalNumber
    else countFibbonachi(ordinalNumber - 1) + countFibbonachi(ordinalNumber - 2)
}

fun outputNum(fibbonachi: Int) {
    println(fibbonachi)
}
