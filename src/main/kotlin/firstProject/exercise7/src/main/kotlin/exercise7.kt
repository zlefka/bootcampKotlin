import java.io.File

fun main() {
    startMinMaxProgram()
}

fun startMinMaxProgram() {
    val listOfElements = readPath()
    if (listOfElements != null) {
        val listMinMax = findMinMax(listOfElements)
        outputMinMax(listMinMax, listOfElements)
    }
}

fun outputMinMax(listMinMax: MutableList<Double>, listOfElements: MutableList<Double>) {
    println(listOfElements[0].toInt().toString())
    println(listOfElements.subList(1, listOfElements.size).joinToString(" "))
    File("result.txt").writeText(listMinMax.joinToString(" "))
    println("Saving min and max values in file")
}

fun findMinMax(listOfElements: MutableList<Double>): MutableList<Double> {
    val sortedList = listOfElements.subList(1, listOfElements.size).sorted()
    val newMinMaxList = mutableListOf<Double>()
    newMinMaxList.add(sortedList.first())
    newMinMaxList.add(sortedList.last())
    return newMinMaxList
}


fun readPath(): MutableList<Double>? {
    val filePath = readlnOrNull() ?: return null
    val fileOpen = File(filePath)
    if (!fileOpen.exists()) {
        println("Input error. File isn't exist")
        return null
    }

    val content = fileOpen.readText().trim()
    val tokens = content.split("\\s+".toRegex())

    val amount = tokens[0].toInt()
    val numbers = mutableListOf<Double>()

    if (amount <= 0) {
        println("Input error. Size <= 0")
        return null
    } else {
        numbers.add(amount.toDouble())

        var index = 1
        var count = 0

        while (count < amount && index < tokens.size) {
            val number = tokens[index].toDoubleOrNull()
            if (number != null) {
                numbers.add(number)
                count++
            }
            index++
        }
        if (count < amount) {
            println("Input error. Insufficient number of elements")
            return null
        }
    }
    return numbers
}