fun main() {
    startProgram()
}

fun startProgram() {
    val pets = mutableListOf<Animal>()
    while (true) {
        try {
            val amount = readln().toInt()
            repeat(amount) {
                val type = readln()
                if (type != "cat" && type != "dog") {
                    println("Incorrect input. Unsupported pet type")
                    return@repeat
                }
                val name = readln()
                val age = readln().toInt()
                if (age <= 0) {
                    println("Incorrect input. Age <= 0")
                    return@repeat
                }
                val pet = if (type == "cat") Cat(name, age) else Dog(name, age)
                pets.add(pet)
            }
            val iterator = AnimalIterator(pets)
            while (iterator.hasNext()) {
                val pet = iterator.next()
                println(pet)
            }
            iterator.reset()
            break
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}