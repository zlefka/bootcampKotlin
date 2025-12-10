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
            val newPets = changeAge(pets)
            newPets.asSequence().forEach { println(it) }
            break
        } catch (e: NumberFormatException) {
            println("Couldn't parse a number. Please, try again")
        }
    }
}

fun changeAge(pets: MutableList<Animal>): MutableList<Animal> {
    return pets.asSequence().map { pet ->
        when {
            pet.getAge() > 10 -> {
                when (pet) {
                    is Dog -> Dog(pet.getName(), pet.getAge() + 1)
                    is Cat -> Cat(pet.getName(), pet.getAge() + 1)
                    else   -> pet
                }
            }

            else              -> pet
        }
    }.toMutableList()
}
