fun main() {
    startFilterEx9()
}

fun startFilterEx9() {
    val numOfStr = readln().toInt()
    if (numOfStr <= 0) return
    val inputStr = mutableListOf<String>()
    repeat(numOfStr) {
        val lines = readln()
        inputStr.add(lines)
    }
    val subStr = readln()
    val newList = mutableListOf<String>()
    for (line in inputStr) {
        if (line.contains(subStr)) {
            newList.add(line)
        }
    }
    println(newList.joinToString(", "))
}