fun main() {
    startSequence()
}

fun startSequence() {
    val input = readlnOrNull() ?: ""
    var index = 0
    var prevNum: Int? = null
    var position = 0
    var isOrdered = true
    var violationPosition = 0
    var hasNumbers = false

    while (index < input.length) {
        while (index < input.length && input[index] == ' ') {
            index++
        }
        if (index >= input.length) break

        val start = index
        while (index < input.length && input[index] != ' ') {
            index++
        }

        val numberStr = input.substring(start, index)
        val number = numberStr.toIntOrNull() ?: break

        position++
        hasNumbers = true

        if (prevNum == null) {
            prevNum = number
        } else {
            if (number <= prevNum) {
                isOrdered = false
                violationPosition = position
                break
            }
            prevNum = number
        }
    }
    if (!hasNumbers) println("Input error")
    else if (!isOrdered) println("The sequence is not ordered from the ordinal number of the number $violationPosition")
    else println("The sequence is ordered in ascending order")
}