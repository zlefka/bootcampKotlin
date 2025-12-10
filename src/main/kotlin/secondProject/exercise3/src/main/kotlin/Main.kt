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
                if (type != "cat" && type != "dog" && type != "guinea" && type != "hamster") {
                    println("Incorrect input. Unsupported pet type")
                    return@repeat
                }
                val name = readln()
                val age = readln().toInt()
                if (age <= 0) {
                    println("Incorrect input. Age <= 0")
                    return@repeat
                }
                val pet = when (type) {
                    "cat"    -> Cat(name, age)
                    "dog"    -> Dog(name, age)
                    "guinea" -> GuineaPig(name, age)
                    else     -> Hamster(name, age)
                }
                pets.add(pet)
            }
            pets.filter { it is Herbivore }.forEach { println(it) }
            pets.filter { it is Omnivore }.forEach { println(it) }
            break
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}