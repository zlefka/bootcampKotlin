package task2

fun main() {
    startProgram()
}

fun startProgram() {
    val pets = mutableListOf<Animal>()
    while (true) {
        try {
            val amount = readln().toInt()
            for (i in 1..amount) {
                val type = readln()
                if (type != "cat" && type != "dog") {
                    println("Incorrect input. Unsupported pet type")
                    continue
                }
                val name = readln()
                val age = readln().toInt()
                if (age <= 0) {
                    println("Incorrect input. Age <= 0")
                    continue
                }
                val mass = readln().toDouble()
                if (mass <= 0) {
                    println("Incorrect input. Mass  <= 0")
                    continue
                }
                val pet = if (type == "cat") Cat(name, age, mass) else Dog(name, age, mass)
                pets.add(pet)
            }
            pets.forEach { println(it) }
            break
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}